package br.com.fiap.main;

import br.com.fiap.beans.*;

import javax.swing.*;
import java.time.LocalDate;

public class TesteSistemaHC {

    // Métodos auxiliares para entrada de dados
    static String texto(String j) {
        return JOptionPane.showInputDialog(j);
    }

    static int inteiro(String j) {
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    static double quebrado(String j) {
        return Double.parseDouble(JOptionPane.showInputDialog(j));
    }

    static boolean boleano(String j) {
        int resposta = JOptionPane.showConfirmDialog(null, j, "Confirme", JOptionPane.YES_NO_OPTION);
        return resposta == JOptionPane.YES_OPTION;
    }

    public static void main(String[] args) {

        // Paciente: nome, idade, cpf, rg, cartaoSUS
        Paciente objPaciente = new Paciente(
                texto("Nome do paciente:"),
                inteiro("Idade do paciente:"),
                texto("CPF do paciente:"),
                texto("RG do paciente:"),
                texto("Email do paciente:"),
                texto("Telefone do paciente:"),
                texto("Número do Cartão SUS:"),
                texto("Data data de cadastro (ex: 14/10/2025): "),
                texto("Observações:")
        );

        // Endereço
        Endereco objEndereco = new Endereco(
                texto("Logradouro:"),
                inteiro("Número:"),
                texto("Complemento:"),
                texto("CEP:"),
                texto("Bairro:"),
                texto("Cidade:"),
                texto("Estado:"),
                texto("Pais:")
        );
        objPaciente.setEndereco(objEndereco);

        // Acessibilidade
        Acessibilidade objAcessibilidade = new Acessibilidade(
                boleano("Deseja fonte ampliada?"),
                boleano("Deseja lembrete por ligação?"),
                boleano("Deseja lembrete por SMS?"),
                texto("Tem necessidades especiais? Descreva ")
        );
        objPaciente.setAcessibilidade(objAcessibilidade);

        // Contato de emergência
        ContatoEmergencia objContato = new ContatoEmergencia(
                texto("Nome do contato de emergência:"),
                texto("Telefone do contato de emergência:"),
                texto("Parentesco:")
        );
        objPaciente.setContatoEmergencia(objContato);

        // Especialidade
        Especialidade objEspecialidade = new Especialidade(
                1,
                texto("Especialidade desejada (ex: Clínica Geral):"),
                texto("Descrição (opcional): ")
        );

        // Profisssional
        Profissional objProfissional = new Profissional(
                1,
                texto("Nome do profissional:"),
                texto("CRM do profissional:"),
                objEspecialidade
        );

        // Consulta
        Consulta objConsulta = new Consulta(
                inteiro("ID da consulta"),
                texto("Data da consulta (ex: 25/06/2025): "),
                texto("Horário da consulta (ex: 14:00): "),
                texto("Duração: "),
                texto("Sala: "),
                texto("Status: ")
        );
        objConsulta.setEspecialidade(objEspecialidade);

        // Agendamento
        Agendamento objAgendamento = new Agendamento(objPaciente, objConsulta);

        // Agenda
        Agenda objAgenda = new Agenda(1, "Ativa", "Agenda de consultas do paciente", LocalDate.now().toString());
        objAgenda.adicionarAgendamento(objAgendamento);

        // Lembrete
        Lembrete objLembrete = new Lembrete(
                objPaciente.getAcessibilidade().isLembreteSms() ? "SMS" :
                        objPaciente.getAcessibilidade().isLembreteLigacao() ? "Ligação" : "Nenhum",
                "Sua consulta é no dia " + objConsulta.getData() + " às " + objConsulta.getHorario()
        );
        objLembrete.enviar();

        // Atendimento
        Atendimento objAtendimento = new Atendimento(
                objAgendamento,
                texto("Observações do atendimento:"),
                boleano("O paciente compareceu à consulta?"),
                texto("Profissional Responsável: ")
        );


        // SAÍDA FINAL VIA SYSTEM.OUT
        System.out.println("======= RESUMO DO ATENDIMENTO =======");
        System.out.println(objPaciente);
        System.out.println(objPaciente.getEndereco());
        System.out.println(objPaciente.getAcessibilidade());
        System.out.println(objPaciente.getContatoEmergencia());
        System.out.println(objAgendamento);
        System.out.println(objAgenda);
        System.out.println(objLembrete);
        System.out.println(objAtendimento);
        System.out.println("=====================================");

      /*  if (!objAtendimento.isCompareceu()) {
            objAgenda.cancelarAtendimento(objAgendamento);
            System.out.println("\nAgendamento cancelado. Nova agenda:");
            System.out.println(objAgenda);
        }  */
    }
}
