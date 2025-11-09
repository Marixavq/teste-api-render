package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import javax.swing.*;
import java.sql.SQLException;

public class AtualizarConsulta {

    // Metodo auxiliar para entrada de texto
    static String texto(String j) {
        return JOptionPane.showInputDialog(j);
    }

    // Metodo auxiliar para entrada de número inteiro
    static int inteiro(String j) {
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // Instanciando o DAO de Consulta para acessar os métodos de CRUD
        ConsultaDAO consultaDAO = new ConsultaDAO();

        // Criando um objeto Consulta
        Consulta objConsulta = new Consulta();

        // Solicitando o ID para atualizar
        objConsulta.setIdConsulta(inteiro("Informe o ID da consulta para ser atualizada:"));

        // Solicitando novos dados da consulta para inserir no banco
        objConsulta.setData(texto("Data da consulta: (ex: 14/10/2025): "));
        objConsulta.setHorario(texto("Horário da consulta (ex: 14:00):"));
        objConsulta.setDuracao(texto("Duração (ex: 30 min):"));
        objConsulta.setSala(texto("Sala(ex: Zoom):"));
        objConsulta.setStatus(texto("Informe o status (ex: Ativa): "));

        // Chamando o metodo atualizar do DAO
        // O mtodo retorna uma mensagem confirmando se a atualização foi realizada
        System.out.println(consultaDAO.atualizarConsulta(objConsulta));
    }
}

