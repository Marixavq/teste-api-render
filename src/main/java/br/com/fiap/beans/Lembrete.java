package br.com.fiap.beans;

public class Lembrete {

    private Paciente paciente;
    private Atendimento atendimento;
    private String tipo; // SMS, Ligação
    private String mensagem;

    public Lembrete() {
    }

    public Lembrete(String tipo, String mensagem) {
        this.tipo = tipo;
        this.mensagem = mensagem;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Atendimento getAtendimento() {
        return atendimento;
    }

    public void setAtendimento(Atendimento atendimento) {
        this.atendimento = atendimento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void enviar() {
        System.out.println("Enviando lembrete por " + tipo + ": " + mensagem);
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo + " | Mensagem: " + mensagem;
    }
}
