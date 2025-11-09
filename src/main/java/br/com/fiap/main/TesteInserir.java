package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteInserir {

    // Metodo auxiliar para entrada de texto
    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }

    // Metodo auxiliar para entrada de número inteiro
    static int inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciando o DAO de Paciente para acessar os métodos de CRUD
        PacienteDAO pacienteDAO = new PacienteDAO();

        // Criando um objeto Paciente

        Paciente objPaciente = new Paciente();

        // Solicitando ao usuário os dados da pessoa para inserir no banco
        // Nome da pessoa
        objPaciente.setNome(texto("Informe o nome do paciente:"));

        // Idade da pessoa
        objPaciente.setIdade(inteiro("Informe a idade do paciente:"));

        // CPF do paciente (identificador único no banco)
        objPaciente.setCpf(texto("Informe o CPF do paciente:"));

        // RG do paciente
        objPaciente.setRg(texto("Informe o RG do paciente:"));

        objPaciente.setEmail(texto("Informe o email do paciente:"));

        objPaciente.setTelefone(texto("Informe o seu telefone:"));

        objPaciente.setCartaoSUS(texto("Informe o novo número do cartão do SUS:"));

        objPaciente.setDataCadastro(texto("Informe a data de cadastro (ex: 14/10/2025): "));

        objPaciente.setObservacoes(texto("Observações:"));

        // Chamando o metodo inserir do DAO e exibindo o retorno no console
        // O metodo retorna uma mensagem confirmando se a pessoa foi cadastrada
        System.out.println(pacienteDAO.inserir(objPaciente));
    }
}
