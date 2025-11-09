package br.com.fiap.beans;

public class Atendimento {

    private Agendamento agendamento;
    private String observacao;
    private boolean compareceu;
    private String profissionalResponsavel;

    public Atendimento() {
        this.compareceu = true;
    }

    public Atendimento(Agendamento agendamento, String observacao, boolean compareceu, String profissionalResponsavel) {
        this.agendamento = agendamento;
        this.observacao = observacao;
        this.compareceu = compareceu;
        this.profissionalResponsavel = profissionalResponsavel;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public boolean isCompareceu() {
        return compareceu;
    }

    public void setCompareceu(boolean compareceu) {
        this.compareceu = compareceu;
    }

    @Override
    public String toString() {

        return "Comparecimento: " + (compareceu ? "Sim" : "Não") +
                "\nObservação: " + (observacao.isEmpty() ? "Nenhuma" : observacao) +
                "\nProfissional Responsavel: " + profissionalResponsavel;
    }
}
