package br.com.fiap.dao;

import br.com.fiap.beans.*;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    private Connection minhaConexao;

    public ConsultaDAO() throws SQLException, ClassNotFoundException {
        this.minhaConexao = new ConexaoFactory().conexao();
    }

    // Insert
    public String inserirConsulta(Consulta consulta) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement
                ("INSERT INTO HC_CONSULTA(ID_CONSULTA, ID_ESPECIALIDADE, ID_PROFISSIONAL, DATA, HORARIO, DURACAO, SALA, STATUS) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

        //os ids foram inseridos diretamente para não quebrar a integridade referencial do BD
        stmt.setInt(1, 1); // id_consulta
        stmt.setInt(2, 1); // id_especialidade
        stmt.setInt(3, 1); // id_profissional

        // DATA
        stmt.setDate(4, java.sql.Date.valueOf(consulta.getData().split(" ")[0]));

        // HORARIO (VARCHAR2)
        String horarioFormatado = consulta.getHorario();
        if (horarioFormatado.length() == 5) { // "HH:mm"
            horarioFormatado += ":00";          // transforma em "HH:mm:00"
        }
        stmt.setString(4, horarioFormatado);

        stmt.setString(5, consulta.getHorario());
        stmt.setString(6, consulta.getDuracao());
        stmt.setString(7, consulta.getSala());
        stmt.setString(8, consulta.getStatus());

        stmt.execute();

        stmt.close();

        return "Consulta cadastrada com sucesso!";
    }

    // Delete
    public String deletarConsulta(int id_consulta) throws SQLException {
        PreparedStatement stmt = minhaConexao.prepareStatement
                ("DELETE FROM HC_CONSULTA WHERE ID_CONSULTA = ?");

        stmt.setInt(1, id_consulta);

        int linhasAfetadas = stmt.executeUpdate();
        stmt.close();

        if (linhasAfetadas > 0) {
            return "Consulta deletada com sucesso!";
        } else {
            return "Nenhuma consulta encontrada com esse ID.";
        }
    }

    // Update
    public String atualizarConsulta(Consulta consulta) throws SQLException {
        // Buscar ID do profissional pelo nome
        PreparedStatement stmtProf = minhaConexao.prepareStatement(
                "SELECT ID_PROFISSIONAL FROM HC_PROFISSIONAL WHERE NOME_PROFISSIONAL = ?"
        );
        stmtProf.setString(1, consulta.getProfissional().getNomeProfissional());
        ResultSet rsProf = stmtProf.executeQuery();

        if (!rsProf.next()) {
            rsProf.close();
            stmtProf.close();
            return "Profissional não encontrado!";
        }
        int idProfissional = rsProf.getInt("ID_PROFISSIONAL");
        rsProf.close();
        stmtProf.close();

        // Buscar ID da especialidade pelo nome
        PreparedStatement stmtEsp = minhaConexao.prepareStatement(
                "SELECT ID_ESPECIALIDADE FROM HC_ESPECIALIDADE WHERE NOME_ESPECIALIDADE = ?"
        );
        stmtEsp.setString(1, consulta.getEspecialidade().getNomeEspecialidade());
        ResultSet rsEsp = stmtEsp.executeQuery();

        if (!rsEsp.next()) {
            rsEsp.close();
            stmtEsp.close();
            return "Especialidade não encontrada!";
        }
        int idEspecialidade = rsEsp.getInt("ID_ESPECIALIDADE");
        rsEsp.close();
        stmtEsp.close();

        // Atualizar a consulta
        PreparedStatement stmt = minhaConexao.prepareStatement(
                "UPDATE HC_CONSULTA SET ID_ESPECIALIDADE = ?, ID_PROFISSIONAL = ?, DATA = ?, HORARIO = ?, DURACAO = ?, SALA = ?, STATUS = ? WHERE ID_CONSULTA = ?"
        );

        stmt.setInt(1, idEspecialidade);
        stmt.setInt(2, idProfissional);

        // DATA
        stmt.setDate(3, java.sql.Date.valueOf(consulta.getData().split(" ")[0]));

        // HORARIO
        String horarioFormatado = consulta.getHorario();
        if (horarioFormatado.length() == 5) {
            horarioFormatado += ":00";
        }
        stmt.setString(4, horarioFormatado);

        stmt.setString(5, consulta.getDuracao());
        stmt.setString(6, consulta.getSala());
        stmt.setString(7, consulta.getStatus());
        stmt.setInt(8, consulta.getIdConsulta());

        stmt.executeUpdate();
        stmt.close();

        return "Consulta atualizada com sucesso!";
    }


    // Select - Buscar todos
    public List<Consulta> selecionarConsulta() throws SQLException {
        List<Consulta> lista = new ArrayList<>();

        PreparedStatement stmt = minhaConexao.prepareStatement(
                "SELECT c.ID_CONSULTA, c.DATA, c.HORARIO, c.DURACAO, c.SALA, c.STATUS, " +
                        "e.NOME_ESPECIALIDADE, p.NOME_PROFISSIONAL " +
                        "FROM HC_CONSULTA c " +
                        "INNER JOIN HC_ESPECIALIDADE e ON c.ID_ESPECIALIDADE = e.ID_ESPECIALIDADE " +
                        "INNER JOIN HC_PROFISSIONAL p ON c.ID_PROFISSIONAL = p.ID_PROFISSIONAL"
        );

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Especialidade esp = new Especialidade(
                    0, rs.getString("NOME_ESPECIALIDADE"), "");
            Profissional prof = new
                    Profissional(0, rs.getString("NOME_PROFISSIONAL"), "", esp);


            Consulta consulta = new Consulta(
                    rs.getInt("ID_CONSULTA"),
                    rs.getString("DATA"),
                    rs.getString("HORARIO"),
                    rs.getString("DURACAO"),
                    rs.getString("SALA"),
                    rs.getString("STATUS"));

            consulta.setEspecialidade(esp);
            consulta.setProfissional(prof);

            lista.add(consulta);
        }

        rs.close();
        stmt.close();

        return lista;
    }

}
