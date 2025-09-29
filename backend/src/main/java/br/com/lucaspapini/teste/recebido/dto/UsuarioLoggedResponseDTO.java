package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Usuario;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UsuarioLoggedResponseDTO {
    private Long id;
    private String fullName;
    private String document;
    private String login;

    private BigDecimal saldo;
    private BigDecimal saldoDevedor;
    private LocalDateTime dataCriacao;

    public UsuarioLoggedResponseDTO() {
    }

    public UsuarioLoggedResponseDTO(LocalDateTime dataCriacao, String document, String fullName, Long id, String login, BigDecimal saldo, BigDecimal saldoDevedor) {
        this.dataCriacao = dataCriacao;
        this.document = document;
        this.fullName = fullName;
        this.id = id;
        this.login = login;
        this.saldo = saldo;
        this.saldoDevedor = saldoDevedor;
    }

    public UsuarioLoggedResponseDTO(Usuario entity) {
        id = entity.getId();
        fullName = entity.getNomeCompleto();
        document = entity.getCpf();
        login = entity.getLogin();
        saldo = entity.getSaldo();
        saldoDevedor = entity.getSaldoDevedor();
        dataCriacao = entity.getDataCriacao();
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public String getDocument() {
        return document;
    }

    public String getFullName() {
        return fullName;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public BigDecimal getSaldoDevedor() {
        return saldoDevedor;
    }
}
