package br.com.lucaspapini.teste.recebido.projections;

public interface UsuarioDetailsProjection {
    String getLogin();
    String getPassword();
    Long getRoleId();
    String getAuthority();
}
