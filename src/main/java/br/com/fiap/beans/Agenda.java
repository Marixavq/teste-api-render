package br.com.fiap.beans;

import java.util.ArrayList;
import java.util.List;

public class Agenda {

    private int idAgenda;
    private List<Agendamento> agendamentos;
    private String status; // Ativa, Cancelada, Reagendada
    private String observacoes;
    private String dataCriacao;

    // Construtor vazio
    public Agenda() {
        this.agendamentos = new ArrayList<>();
        this.status = "Ativa";
    }

    // Construtor cheio
    public Agenda(int idAgenda, String status, String observacoes, String dataCriacao) {
        this.idAgenda = idAgenda;
        this.status = status;
        this.observacoes = observacoes;
        this.dataCriacao = dataCriacao;
        this.agendamentos = new ArrayList<>();
    }

    // Getters e Setters
    public int getIdAgenda() {
        return idAgenda;
    }

    public void setIdAgenda(int idAgenda) {
        this.idAgenda = idAgenda;
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentos;
    }

    public void setAgendamentos(List<Agendamento> agendamentos) {
        this.agendamentos = agendamentos;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    // Métodos de operação
    public void adicionarAgendamento(Agendamento agendamento) {
        agendamentos.add(agendamento);
    }
/*
    public void cancelarAgendamento(Agendamento agendamento) {
        agendamento.setCompareceu(false);
        this.status = "Cancelada";
    } */

    public void remarcarAgendamento(Agendamento agendamento, String novaData, String novoHorario) {
        agendamento.getConsulta().setData(novaData);
        agendamento.getConsulta().setHorario(novoHorario);
        this.status = "Reagendada";
    }

    @Override
    public String toString() {
        return "Agenda " +
                "\nID agenda: " + idAgenda +
                "\nstatus: " + status +
                "\nObservações: " + observacoes +
                "\nTotalAgendamentos: " + (agendamentos != null ? agendamentos.size() : 0);
    }
}
