package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Transacao;
import br.com.lucaspapini.teste.recebido.enums.TipoTransacaoEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DepositResponseDTO {
    private Long id;

    private TipoTransacaoEnum tipoTransacao;

    private BigDecimal valor = BigDecimal.ZERO;

    private BigDecimal juros = BigDecimal.ZERO;

    private BigDecimal saldoAnterior = BigDecimal.ZERO;

    private BigDecimal saldoAtual = BigDecimal.ZERO;

    private LocalDateTime dataHora;

    public DepositResponseDTO() {
    }

    public DepositResponseDTO(LocalDateTime dataHora, Long id, BigDecimal juros, BigDecimal saldoAnterior, BigDecimal saldoAtual, TipoTransacaoEnum tipoTransacao, BigDecimal valor) {
        this.dataHora = dataHora;
        this.id = id;
        this.juros = juros;
        this.saldoAnterior = saldoAnterior;
        this.saldoAtual = saldoAtual;
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
    }

    public DepositResponseDTO(Transacao entity) {
        id = entity.getId();
        tipoTransacao = entity.getTipoTransacao();
        valor = entity.getValor();
        juros = entity.getJuros();
        saldoAnterior = entity.getSaldoAnterior();
        saldoAtual = entity.getSaldoAtual();
        dataHora = entity.getDataHora();
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getJuros() {
        return juros;
    }

    public BigDecimal getSaldoAnterior() {
        return saldoAnterior;
    }

    public BigDecimal getSaldoAtual() {
        return saldoAtual;
    }

    public TipoTransacaoEnum getTipoTransacao() {
        return tipoTransacao;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
