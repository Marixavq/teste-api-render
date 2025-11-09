package br.com.fiap.beans;

public class Acessibilidade {

    private Paciente paciente;
    private boolean fonteAmpliada;
    private boolean lembreteLigacao;
    private boolean lembreteSms;
    private String necessidadesEspeciais;

    public Acessibilidade() {
    }

    public Acessibilidade(boolean lembreteSms, boolean lembreteLigacao, boolean fonteAmpliada, String necessidadesEspeciais) {
        this.lembreteSms = lembreteSms;
        this.lembreteLigacao = lembreteLigacao;
        this.fonteAmpliada = fonteAmpliada;
        this.necessidadesEspeciais = necessidadesEspeciais;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public boolean isFonteAmpliada() {
        return fonteAmpliada;
    }

    public void setFonteAmpliada(boolean fonteAmpliada) {
        this.fonteAmpliada = fonteAmpliada;
    }

    public boolean isLembreteLigacao() {
        return lembreteLigacao;
    }

    public void setLembreteLigacao(boolean lembreteLigacao) {
        this.lembreteLigacao = lembreteLigacao;
    }

    public boolean isLembreteSms() {
        return lembreteSms;
    }

    public void setLembreteSms(boolean lembreteSms) {
        this.lembreteSms = lembreteSms;
    }

    public String getNecessidadesEspeciais() {
        return necessidadesEspeciais;
    }

    public void setNecessidadesEspeciais(String necessidadesEspeciais) {
        this.necessidadesEspeciais = necessidadesEspeciais;
    }

    @Override
    public String toString() {
        return "Acessibilidade: " +
                "\nFonte Ampliada: " + (fonteAmpliada ? "Sim" : "Não") +
                "\nLembrete por Ligação: " + (lembreteLigacao ? "Sim" : "Não") +
                "\nLembrete por SMS: " + (lembreteSms ? "Sim" : "Não") +
                "\nNecessidades Especiais (descreva): " + necessidadesEspeciais;
    }
}

