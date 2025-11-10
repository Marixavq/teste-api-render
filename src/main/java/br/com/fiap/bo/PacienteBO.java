package br.com.fiap.bo;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.List;

public class PacienteBO {

    private PacienteDAO dao = new PacienteDAO();

    public PacienteBO() throws SQLException, ClassNotFoundException {
    }

    public String validarCadastro(Paciente paciente) throws SQLException, ClassNotFoundException {
        if (paciente.getNome() == null || paciente.getNome().isEmpty()) {
            return "Nome inválido.";
        }
        if (paciente.getCpf() == null || paciente.getCpf().length() < 11) {
            return "CPF inválido.";
        }
        dao.inserir(paciente);
        return "Paciente cadastrado com sucesso.";
    }

    public List<Paciente> listar() throws SQLException, ClassNotFoundException {
        return dao.selecionar();
    }

    public Paciente buscarPorCpf(String cpf) throws SQLException, ClassNotFoundException {
        return dao.selecionarPorCpf(cpf);
    }

    public void atualizar(Paciente p) throws SQLException, ClassNotFoundException {
        dao.atualizar(p);
    }

    public void deletar(String cpf) throws SQLException, ClassNotFoundException {
        dao.deletar(cpf);
    }
}
