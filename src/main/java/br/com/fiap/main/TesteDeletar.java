package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteDeletar {

    // Metodo auxiliar para solicitar entrada de texto ao usuário
    static String texto(String j) {
        return JOptionPane.showInputDialog(j);
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciando o DAO de Paciente para acessar os métodos de CRUD
        PacienteDAO pacienteDAO = new PacienteDAO();

        // Criando um objeto paciente
        Paciente objPaciente = new Paciente();

        // Solicitando ao usuário o CPF da paciente que deseja deletar
        // CPF é o identificador único no nosso banco para excluir registros
        objPaciente.setCpf(texto("Informe o CPF do paciente para ser deletada:"));

        // Chamando o metodo deletar do DAO e exibindo o retorno no console
        // O metodo retorna uma mensagem informando se a exclusão foi bem-sucedida
        System.out.println(pacienteDAO.deletar(objPaciente.getCpf()));
    }
}
