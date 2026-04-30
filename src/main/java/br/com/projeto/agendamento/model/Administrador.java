package br.com.projeto.agendamento.model;

public class Administrador extends Usuario {
    public Administrador(int idUsuario, String nome, String email, String senha) {
        super(idUsuario, nome, email, senha);
    }

    public Administrador(String email) {
        super(email);
    }

    public Administrador(String email, String senha) {
        super(email, senha);
    }
}
