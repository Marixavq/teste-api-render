package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteAtualizar {

    // Metodo auxiliar para entrada de texto
    static String texto(String j) {
        return JOptionPane.showInputDialog(j);
    }

    // Metodo auxiliar para entrada de número inteiro
    static int inteiro(String j) {
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciando o DAO de Paciente para acessar os métodos de CRUD
        PacienteDAO pacienteDAO = new PacienteDAO();

        // Criando um objeto Paciente
        Paciente objPaciente = new Paciente();

        // Solicitando ao usuário os dados do paciente que deseja atualizar
        // CPF será usado para identificar a paciente no banco
        objPaciente.setCpf(texto("Informe o CPF do paciente a ser atualizado:"));

        // Solicitando os novos dados
        objPaciente.setNome(texto("Informe o novo nome do paciente:"));

        objPaciente.setIdade(inteiro("Informe a nova idade do paciente:"));

        objPaciente.setRg(texto("Informe o novo RG do paciente:"));

        objPaciente.setEmail(texto("Informe o novo email do paciente:"));

        objPaciente.setTelefone(texto("Informe o novo seu telefone:"));

        objPaciente.setCartaoSUS(texto("Informe o novo número do cartão do SUS:"));

        objPaciente.setDataCadastro(texto("Informe a data do cadastro (ex: 14/10/2025): "));

        objPaciente.setObservacoes(texto("Observações:"));

        // Chamando o metodo atualizar do DAO
        // O mtodo retorna uma mensagem confirmando se a atualização foi realizada
        System.out.println(pacienteDAO.atualizar(objPaciente));


    }
}
