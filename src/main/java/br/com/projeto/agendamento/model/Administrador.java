package br.com.projeto.agendamento.model;

public class Administrador extends Usuario {
    public Administrador(int idUsuario, String nome, String email, String senha) {
        super(idUsuario, nome, email, senha);
    }

    public Administrador(String nome, String email, String senha) {
        super(nome, email, senha);
    }
}
