package br.com.fiap.beans;

public class Profissional {
    private int idProfissional;
    private String nomeProfissional;
    private String crmProfissional;
    private Especialidade especialidade;

    public Profissional() {
    }

    public Profissional(int idProfissional, String nomeProfissional, String crmProfissional, Especialidade especialidade) {
        this.idProfissional = idProfissional;
        this.nomeProfissional = nomeProfissional;
        this.crmProfissional = crmProfissional;
        this.especialidade = especialidade;
    }

    public int getIdProfissional() {
        return idProfissional;
    }

    public void setIdProfissional(int idProfissional) {
        this.idProfissional = idProfissional;
    }

    public String getNomeProfissional() {
        return nomeProfissional;
    }

    public void setNomeProfissional(String nomeProfissional) {
        this.nomeProfissional = nomeProfissional;
    }

    public String getCrmProfissional() {
        return crmProfissional;
    }

    public void setCrmProfissional(String crmProfissional) {
        this.crmProfissional = crmProfissional;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return "Profissional" +
                "idProfissional:" + idProfissional +
                "Nome Profissional: " + nomeProfissional +
                "CRM Profissional: " + crmProfissional +
                "Especialidade: " + especialidade;
    }
}