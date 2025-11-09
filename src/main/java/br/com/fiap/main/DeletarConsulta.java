package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import javax.swing.*;
import java.sql.SQLException;

public class DeletarConsulta {

        // Metodo auxiliar para solicitar entrada de texto ao usuário
        static String texto(String j) {
            return JOptionPane.showInputDialog(j);
        }

        static int inteiro(String j) {
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

        public static void main(String[] args) throws SQLException, ClassNotFoundException {

            ConsultaDAO consultaDAO = new ConsultaDAO();

            // Criando um objeto consulta
            Consulta objConsulta = new Consulta();

            // Solicitando o ID para deletar
            objConsulta.setIdConsulta(inteiro("Informe o ID da consulta para ser deletada:"));

            // O metodo retorna uma mensagem informando se a exclusão foi bem-sucedida
            System.out.println(consultaDAO.deletarConsulta(objConsulta.getIdConsulta()));
        }
    }

