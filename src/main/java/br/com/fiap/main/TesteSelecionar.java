package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteSelecionar {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciar objeto do DAO
        PacienteDAO objPacienteDAO = new PacienteDAO();

        // Selecionar todas is pacientes
        List<Paciente> listaPacientes = (ArrayList<Paciente>) objPacienteDAO.selecionar();

        if (listaPacientes != null && !listaPacientes.isEmpty()) {
            // foreach
            for (Paciente paciente : listaPacientes) {
                System.out.println(
                        "Nome: " + paciente.getNome() + "\n" +
                                "Idade: " + paciente.getIdade() + "\n" +
                                "CPF: " + paciente.getCpf() + "\n" +
                                "RG: " + paciente.getRg() + "\n" +
                                "Email: " + paciente.getEmail() + "\n" +
                                "Telefone: " + paciente.getTelefone() + "\n" +
                                "Cartão SUS: " + paciente.getCartaoSUS() + "\n" +
                                "Data de cadastro: " + paciente.getDataCadastro() + "\n" +
                                "Observações: " + paciente.getObservacoes() + "\n" +
                                "\n----------------------"
                );
            }
        } else {
            System.out.println("Nenhum paciente encontrada no banco.");
        }
    }
}
