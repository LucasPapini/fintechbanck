package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Transacao;
import br.com.lucaspapini.teste.recebido.enums.TipoTransacaoEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagamentoCreateContaDTO {
    private Long idUsuario;
    private BigDecimal valor;
    private LocalDateTime dataPagamento;
    private TipoTransacaoEnum tipoTransacao;
    private String descricao;

    public PagamentoCreateContaDTO() {
    }

    public PagamentoCreateContaDTO(LocalDateTime dataPagamento, String descricao, Long idUsuario, TipoTransacaoEnum tipoTransacao, BigDecimal valor) {
        this.dataPagamento = dataPagamento;
        this.descricao = descricao;
        this.idUsuario = idUsuario;
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
    }

    public PagamentoCreateContaDTO(Transacao entity) {
        dataPagamento = entity.getDataHora();
        descricao = entity.getDescricao();
        idUsuario = entity.getId();
        tipoTransacao = entity.getTipoTransacao();
        valor = entity.getValor();
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public TipoTransacaoEnum getTipoTransacao() {
        return tipoTransacao;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
