package br.com.fiap.beans;

public class ContatoEmergencia {

    private Paciente paciente;
    private String nome;
    private String telefone;
    private String parentesco;

    public ContatoEmergencia() {
    }

    public ContatoEmergencia(String nome, String telefone, String parentesco) {

        this.nome = nome;
        this.telefone = telefone;
        this.parentesco = parentesco;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String contatoFormatado() {
        return parentesco + ": " + nome + " - " + telefone;
    }

    @Override
    public String toString() {
        return "Contato de Emergência: " + contatoFormatado();
    }
}
