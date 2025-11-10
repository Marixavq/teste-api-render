package br.com.fiap.bo;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class ConsultaBO {

    ConsultaDAO consultaDAO;

        // Selecionar
        public ArrayList<Consulta> selecionarConsultaBo() throws ClassNotFoundException, SQLException {
            consultaDAO = new ConsultaDAO();
            // Regra de negocios

            return (ArrayList<Consulta>) consultaDAO.selecionarConsulta();
        }

        // Inserir
        public void inserirConsultaBo(Consulta consulta) throws ClassNotFoundException, SQLException {
            ConsultaDAO consultaDao = new ConsultaDAO();
            // Regra de negocios
            consultaDao.inserirConsulta(consulta);
        }

        // Atualizar
        public void atualizarConsultaBo(Consulta consulta) throws ClassNotFoundException, SQLException {
            ConsultaDAO consultaDao = new ConsultaDAO();
            // Regra de negocios
            consultaDao.atualizarConsulta(consulta);
        }

        // Deletar
        public void deletarConsultaBo(int id) throws ClassNotFoundException, SQLException {
            ConsultaDAO consultaDao = new ConsultaDAO();

            // Regra de negocios

            consultaDao.deletarConsulta(id);
        }


    }
