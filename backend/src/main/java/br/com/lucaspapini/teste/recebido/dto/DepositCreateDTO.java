package br.com.lucaspapini.teste.recebido.dto;

import java.math.BigDecimal;

public class DepositCreateDTO {
    private Long idUsuario;
    private BigDecimal valorDeposito;

    public DepositCreateDTO() {
    }

    public DepositCreateDTO(Long idUsuario, BigDecimal valorDeposito) {
        this.idUsuario = idUsuario;
        this.valorDeposito = valorDeposito;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public BigDecimal getValorDeposito() {
        return valorDeposito;
    }
}
