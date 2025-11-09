package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SelecionarConsulta {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciar objeto do DAO
        ConsultaDAO objConsultaDAO = new ConsultaDAO();

        // Selecionar todas is pacientes
        List<Consulta> listaConsultas = (ArrayList<Consulta>) objConsultaDAO.selecionarConsulta();

        if (listaConsultas != null && !listaConsultas.isEmpty()) {
            // foreach
            for (Consulta consulta : listaConsultas) {
                System.out.println(
                        "ID consulta: " + consulta.getIdConsulta() + "\n" +
                                "Data consulta: " + consulta.getData() + "\n" +
                                "Horário: " + consulta.getHorario() + "\n" +
                                "Duração: " + consulta.getDuracao() + "\n" +
                                "Sala: " + consulta.getSala() + "\n" +
                                "Status: " + consulta.getStatus() + "\n" +
                                "----------------------\n"
                );
            }
        } else {
            System.out.println("Nenhuma consulta encontrada no banco.");
        }
    }
}