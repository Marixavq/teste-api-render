package br.com.fiap.beans;

public class Agendamento {
    private int IdPaciente;
    private Agenda agenda;
    private Paciente paciente;
    private Consulta consulta;
    private String dataHoraAgendada;
    private String status;
    private String observacao;

    public Agendamento() {

    }

    public Agendamento(Paciente paciente, Consulta consulta) {
        this.paciente = paciente;
        this.consulta = consulta;
    }

    public Agenda getAgenda() {
        return agenda;
    }

    public void setAgenda(Agenda agenda) {
        this.agenda = agenda;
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

    public String getDataHoraAgendada() {
        return dataHoraAgendada;
    }

    public void setDataHoraAgendada(String dataHoraAgendada) {
        this.dataHoraAgendada = dataHoraAgendada;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    @Override
    public String toString() {
        return "Agendamento" +
                "\nagenda: " + agenda +
                "\nPaciente: " + paciente.getNome() +
                "\nConsulta: " + consulta +
                "\nData e Hora agendada: " + dataHoraAgendada +
                "\nStatus: " + status +
                "\nObservação: " + observacao;
    }
}
