package br.com.fiap.beans;

public class Paciente {

    private String nome;
    private int idade;
    private String cpf;
    private String rg;
    private String email;
    private String telefone;
    private String cartaoSUS;
    private String dataCadastro;
    private String observacoes;
    private Endereco endereco;
    private Acessibilidade acessibilidade;
    private ContatoEmergencia contatoEmergencia;

    public Paciente() {
    }

    public Paciente(String nome, int idade, String cpf, String rg, String email, String telefone, String cartaoSUS, String dataCadastro, String observacoes) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.rg = rg;
        this.email = email;
        this.telefone = telefone;
        this.cartaoSUS = cartaoSUS;
        this.dataCadastro = dataCadastro;
        this.observacoes = observacoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCartaoSUS() {
        return cartaoSUS;
    }

    public void setCartaoSUS(String cartaoSUS) {
        this.cartaoSUS = cartaoSUS;
    }

    public String getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Acessibilidade getAcessibilidade() {
        return acessibilidade;
    }

    public void setAcessibilidade(Acessibilidade acessibilidade) {
        this.acessibilidade = acessibilidade;
    }

    public ContatoEmergencia getContatoEmergencia() {
        return contatoEmergencia;
    }

    public void setContatoEmergencia(ContatoEmergencia contatoEmergencia) {
        this.contatoEmergencia = contatoEmergencia;
    }

    @Override
    public String toString() {
        return "Paciente" +
                "\nNome: " + nome +
                "\nIdade: " + idade +
                "\nCPF: " + cpf +
                "\nRG: " + rg +
                "\nEmail: " + email +
                "\nTelefone: " + telefone +
                "\nCartaoSUS: " + cartaoSUS +
                "\nData Cadastro: " + dataCadastro +
                "\nObservacoes: " + observacoes;
    }
}
