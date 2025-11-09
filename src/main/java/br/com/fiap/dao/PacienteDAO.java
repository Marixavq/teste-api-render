package br.com.fiap.dao;

import br.com.fiap.beans.Paciente;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    private Connection minhaConexao;

    public PacienteDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // Insert
    public String inserir(Paciente paciente) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement
                ("INSERT INTO HC_PACIENTE (NOME, IDADE, CPF, RG, EMAIL, TELEFONE, CARTAO_SUS, DATA_CADASTRO, OBSERVACOES) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");
        stmt.setString(1, paciente.getNome());
        stmt.setInt(2, paciente.getIdade());
        stmt.setString(3, paciente.getCpf());
        stmt.setString(4, paciente.getRg());
        stmt.setString(5, paciente.getEmail());
        stmt.setString(6, paciente.getTelefone());
        stmt.setString(7, paciente.getCartaoSUS());
        stmt.setString(8, paciente.getDataCadastro());
        stmt.setString(9, paciente.getObservacoes());

        stmt.execute();
        stmt.close();

        return "Paciente cadastrado com sucesso!";
    }

    // Delete
    public String deletar(String cpf) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement
                ("DELETE FROM HC_PACIENTE WHERE CPF = ?");

        stmt.setString(1, cpf);

        stmt.execute();
        stmt.close();

        return "Paciente deletado com sucesso!";
    }

    // Update
    public String atualizar(Paciente paciente) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement
                ("UPDATE HC_PACIENTE SET NOME = ?, IDADE = ?, RG = ?, EMAIL = ?, TELEFONE = ?, CARTAO_SUS = ?, DATA_CADASTRO = ?, OBSERVACOES = ? WHERE CPF = ?");
        stmt.setString(1, paciente.getNome());
        stmt.setInt(2, paciente.getIdade());
        stmt.setString(3, paciente.getRg());
        stmt.setString(4, paciente.getEmail());
        stmt.setString(5, paciente.getTelefone());
        stmt.setString(6, paciente.getCartaoSUS());
        stmt.setString(7, paciente.getDataCadastro());
        stmt.setString(8, paciente.getObservacoes());
        stmt.setString(9, paciente.getCpf());

        stmt.executeUpdate();

        stmt.close();

        return "Paciente atualizado com sucesso!";
    }

    // Select - Buscar todos
    public List<Paciente> selecionar() throws SQLException {
        List<Paciente> lista = new ArrayList<>();

        PreparedStatement stmt = minhaConexao.prepareStatement(
                "SELECT NOME, IDADE, CPF, RG, EMAIL, TELEFONE, CARTAO_SUS, DATA_CADASTRO, OBSERVACOES FROM HC_PACIENTE");

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Paciente paciente = new Paciente(
                    rs.getString("NOME"),
                    rs.getInt("IDADE"),
                    rs.getString("CPF"),
                    rs.getString("RG"),
                    rs.getString("EMAIL"),
                    rs.getString("TELEFONE"),
                    rs.getString("CARTAO_SUS"),
                    rs.getString("DATA_CADASTRO"),
                    rs.getString("OBSERVACOES")

            );
            lista.add(paciente);
        }

        rs.close();
        stmt.close();

        return lista;
    }

    // Select - Buscar por CPF
    public Paciente selecionarPorCpf(String cpf) throws SQLException {
        Paciente paciente = null;

        PreparedStatement stmt = minhaConexao.prepareStatement(
                "SELECT NOME, IDADE, CPF, RG, EMAIL, TELEFONE, CARTAO_SUS, DATA_CADASTRO, OBSERVACOES FROM HC_PACIENTE WHERE CPF = ?");

        stmt.setString(1, cpf);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            paciente = new Paciente(
                    rs.getString("NOME"),
                    rs.getInt("IDADE"),
                    rs.getString("CPF"),
                    rs.getString("RG"),
                    rs.getString("EMAIL"),
                    rs.getString("TELEFONE"),
                    rs.getString("CARTAO_SUS"),
                    rs.getString("DATA_CADASTRO"),
                    rs.getString("OBSERVACOES")
            );
        }

        rs.close();
        stmt.close();

        return paciente;
    }
}



