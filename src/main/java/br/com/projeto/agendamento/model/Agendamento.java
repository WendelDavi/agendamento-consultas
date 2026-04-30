package br.com.projeto.agendamento.model;

import java.time.LocalDateTime;

public class Agendamento {

    private int idAgendamento;
    private Paciente paciente;
    private Consulta consulta;
    private LocalDateTime dataHoraAgendamento;

    public Agendamento (int idAgendamento, Paciente paciente, Consulta consulta, LocalDateTime dataHoraAgendamento) {
        this.idAgendamento = idAgendamento;
        this.paciente = paciente;
        this.consulta = consulta;
        this.dataHoraAgendamento = dataHoraAgendamento;
    }

    public Agendamento(Paciente paciente, Consulta consulta, LocalDateTime dataHoraAgendamento) {
        this.paciente = paciente;
        this.consulta = consulta;
        this.dataHoraAgendamento = dataHoraAgendamento;
    }

    public int getIdAgendamento() {
        return idAgendamento;
    }

    public void setIdAgendamento(int idAgendamento) {
        this.idAgendamento = idAgendamento;
    }
    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
    this.consulta = consulta;
    }

    public LocalDateTime getDataHoraAgendamento() {
        return dataHoraAgendamento;
    }

    public void setDataHoraAgendamento(LocalDateTime dataHoraAgendamento) {
    this.dataHoraAgendamento = dataHoraAgendamento;
    }

    @Override
    public String toString() {
        return "Agendamento{" +
                "idAgendamento=" + idAgendamento +
                ", paciente= " + paciente +
                ", consulta=" + consulta +
                ", dataHoraAgendamento=" + dataHoraAgendamento +
                '}';
    }
}
