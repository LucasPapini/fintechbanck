package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Usuario;

public class UsuarioResponseDTO {
    private Long id;
    private String fullName;
    private String document;
    private String login;

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(String document, String fullName, Long id, String login) {
        this.document = document;
        this.fullName = fullName;
        this.id = id;
        this.login = login;
    }

    public UsuarioResponseDTO(Usuario entity) {
        id = entity.getId();
        fullName = entity.getNomeCompleto();
        document = entity.getCpf();
        login = entity.getLogin();
    }

    public String getDocument() {
        return document;
    }

    public String getLogin() {
        return login;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }
}
