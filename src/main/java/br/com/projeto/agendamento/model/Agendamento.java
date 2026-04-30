package br.com.projeto.agendamento.model;

import java.text.ParseException;
import java.time.LocalDateTime;

public class Agendamento extends Consulta {
    
    private Paciente paciente;
    private LocalDateTime dataHoraAgendamento;

    public Agendamento (Paciente paciente, LocalDateTime dataHoraAgendamento,
                        String especialidade, double valorConsulta) throws ParseException {
        super(especialidade, valorConsulta);
        this.paciente = paciente;
        this.dataHoraAgendamento = dataHoraAgendamento;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public LocalDateTime dataHoraAgendamento() {
        return dataHoraAgendamento;
    }

    @Override
    public String toString() {
        return "Agendamento{" +
                "paciente= " + paciente +
                ", dataHoraAgendamento=" + dataHoraAgendamento +
                ", consulta=" + super.toString() +
                '}';
    }
}
