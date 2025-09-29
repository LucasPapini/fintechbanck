package br.com.lucaspapini.teste.recebido.services;

import br.com.lucaspapini.teste.recebido.dto.*;
import br.com.lucaspapini.teste.recebido.entities.Transacao;
import br.com.lucaspapini.teste.recebido.entities.Usuario;
import br.com.lucaspapini.teste.recebido.enums.TipoTransacaoEnum;
import br.com.lucaspapini.teste.recebido.repositories.TransacaoRepository;
import br.com.lucaspapini.teste.recebido.repositories.UsuarioRepository;
import br.com.lucaspapini.teste.recebido.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Transactional
public class TransacaoService {
    @Autowired
    private TransacaoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private static final BigDecimal TAXA_JUROS = new BigDecimal("1.02");

    public DepositResponseDTO create(DepositCreateDTO deposit) {
        Usuario usuario = usuarioRepository.findById(deposit.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não localizado"));

        BigDecimal saldoAnterior = usuario.getSaldo();
        BigDecimal valorFinal = deposit.getValorDeposito();
        BigDecimal jurossCobrados = BigDecimal.ZERO;

        if (saldoAnterior.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal valorDevedor = saldoAnterior.abs();
            BigDecimal valorComJuros = valorDevedor.multiply(TAXA_JUROS);
            jurossCobrados = valorComJuros.subtract(valorDevedor);

            valorFinal = deposit.getValorDeposito().subtract(valorComJuros);

            if (valorFinal.compareTo(BigDecimal.ZERO) < 0) {
                usuario.setSaldo(valorFinal);
            } else {
                usuario.setSaldo(valorFinal);
                usuario.setSaldoDevedor(BigDecimal.ZERO);
            }
        } else {
            usuario.setSaldo(saldoAnterior.add(deposit.getValorDeposito()));
        }

        Transacao transacao = new Transacao();
        transacao.setUsuario(usuario);
        transacao.setTipoTransacao(TipoTransacaoEnum.DEPOSITO);
        transacao.setJuros(jurossCobrados);
        transacao.setSaldoAnterior(saldoAnterior);
        transacao.setSaldoAtual(usuario.getSaldo());
        transacao.setValor(deposit.getValorDeposito());
        transacao.setDescricao(jurossCobrados.compareTo(BigDecimal.ZERO) > 0 ? "Depósito com cobrança de juros" : "Depósito realizado");
        transacao.setDataHora(LocalDateTime.now());

        transacao = repository.save(transacao);


        return new DepositResponseDTO(transacao);
    }

    public Page<TransacoesResponseDTO> getMyAllTransaction(Long id, Pageable pageable) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não localizado"));

        Page<Transacao> transacaos = repository.searchAllByIdUser(id, pageable);

        return transacaos.map(x -> new TransacoesResponseDTO(x));

    }

    public PagamentoResponseContaDTO createPayment(PagamentoCreateContaDTO payment) {
        Usuario usuario = usuarioRepository.findById(payment.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não localizado"));

        BigDecimal saldoAnterior = usuario.getSaldo();
        BigDecimal novoSaldo = saldoAnterior.subtract(payment.getValor());

        usuario.setSaldo(novoSaldo);

        if (novoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            usuario.setSaldoDevedor(novoSaldo.abs());
        }

        Transacao transacao = new Transacao();
        transacao.setUsuario(usuario);
        transacao.setTipoTransacao(TipoTransacaoEnum.DEPOSITO);
        transacao.setJuros(BigDecimal.ZERO);
        transacao.setSaldoAnterior(saldoAnterior);
        transacao.setSaldoAtual(usuario.getSaldo());
        transacao.setValor(payment.getValor());
        transacao.setDescricao("Pagamento de conta");
        transacao.setDataHora(LocalDateTime.now());

        transacao = repository.save(transacao);


        return new PagamentoResponseContaDTO(transacao);

    }
}
