package br.com.projeto.agendamento.model;

import java.text.ParseException;
import java.time.LocalDateTime;

public class Agendamento {

    private int idAgendamento;
    private Paciente paciente;
    private Consulta consulta;
    private LocalDateTime dataHoraAgendamento;

    public Agendamento (int idAgendamento, Paciente paciente, Consulta consulta, LocalDateTime dataHoraAgendamento) throws ParseException {
        this.idAgendamento = idAgendamento;
        this.paciente = paciente;
        this.consulta = consulta;
        this.dataHoraAgendamento = dataHoraAgendamento;
    }

    
    public int getIdAgendamento() {
        return idAgendamento;
    }
    public Paciente getPaciente() {
        return paciente;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public LocalDateTime dataHoraAgendamento() {
        return dataHoraAgendamento;
    }

    @Override
    public String toString() {
        return "Agendamento{" +
                "idAgendamento=" + idAgendamento +
                ", paciente= " + paciente +
                ", consulta=" + consulta +
                ", dataHoraAgendamento=" + dataHoraAgendamento +
                ", consulta=" + super.toString() +
                '}';
    }
}
