package br.com.lucaspapini.teste.recebido.dto;

public class FieldMessage {
    private String name;
    private String message;

    public FieldMessage(String message, String name) {
        this.message = message;
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public String getName() {
        return name;
    }
}
