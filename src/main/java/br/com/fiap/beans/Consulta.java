package br.com.fiap.beans;

public class Consulta {

    private int idConsulta;
    private Especialidade especialidade;
    private Profissional profissional;
    private String data;
    private String horario;
    private String duracao;
    private String sala;
    private String status;

    public Consulta() {
    }

    public Consulta(int idConsulta, String data, String horario, String duracao, String sala, String status) {
        this.idConsulta = idConsulta;
        this.data = data;
        this.horario = horario;
        this.duracao = duracao;
        this.sala = sala;
        this.status = status;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Data: " + data +
                "\nHorário: " + horario +
                "\n" + especialidade;
    }
}
