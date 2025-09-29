package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Transacao;
import br.com.lucaspapini.teste.recebido.enums.TipoTransacaoEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransacoesResponseDTO {
    private TipoTransacaoEnum tipoTransacao;
    private BigDecimal valor;
    private LocalDateTime data;

    public TransacoesResponseDTO() {
    }

    public TransacoesResponseDTO(LocalDateTime data, TipoTransacaoEnum tipoTransacao, BigDecimal valor) {
        this.data = data;
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
    }

    public TransacoesResponseDTO(Transacao entity) {
        tipoTransacao = entity.getTipoTransacao();
        valor = entity.getValor();
        data = entity.getDataHora();
    }

    public LocalDateTime getData() {
        return data;
    }

    public TipoTransacaoEnum getTipoTransacao() {
        return tipoTransacao;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
