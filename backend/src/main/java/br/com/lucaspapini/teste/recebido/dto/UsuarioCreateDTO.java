package br.com.lucaspapini.teste.recebido.dto;

import br.com.lucaspapini.teste.recebido.entities.Usuario;

public class UsuarioCreateDTO {
    private String fullName;
    private String document;
    private String login;
    private String password;

    public UsuarioCreateDTO() {
    }

    public UsuarioCreateDTO(String document, String fullName, String login, String password) {
        this.document = document;
        this.fullName = fullName;
        this.login = login;
        this.password = password;
    }

    public UsuarioCreateDTO(Usuario entity) {
        fullName = entity.getNomeCompleto();
        document = entity.getCpf();
        login = entity.getLogin();
        password = entity.getPassword();
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
