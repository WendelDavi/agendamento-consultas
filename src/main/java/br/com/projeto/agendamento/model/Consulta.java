package br.com.projeto.agendamento.model;

import java.text.ParseException;

public class Consulta {
    
    private int idConsulta;
    private double valor;
    private String especialidade;

    public Consulta() {
    }

    public Consulta(int idConsulta, String especialidade, double valor) throws ParseException {
        this.idConsulta = idConsulta;
        this.especialidade = especialidade;
        this.valor = valor;
    }

    public Consulta(String especialidade, double valor) {
        this.valor = valor;
        this.especialidade = especialidade;
    }

    // Getters and Setters
    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return especialidade + " R$ " + valor;
    }
}
