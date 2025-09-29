package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Transacao;
import br.com.lucaspapini.teste.recebido.enums.TipoTransacaoEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagamentoResponseContaDTO {
    private Long id;
    private Long idUsuario;
    private BigDecimal valor;
    private LocalDateTime dataPagamento;


    public PagamentoResponseContaDTO() {
    }

    public PagamentoResponseContaDTO(LocalDateTime dataPagamento, Long id, Long idUsuario, BigDecimal valor) {
        this.dataPagamento = dataPagamento;
        this.id = id;
        this.idUsuario = idUsuario;
        this.valor = valor;
    }

    public PagamentoResponseContaDTO(Transacao entity) {
        id = entity.getId();
        dataPagamento = entity.getDataHora();
        idUsuario = entity.getId();
        valor = entity.getValor();
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
