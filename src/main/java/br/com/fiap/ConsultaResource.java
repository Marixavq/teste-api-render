package br.com.fiap;

import br.com.fiap.beans.Consulta;
import br.com.fiap.bo.ConsultaBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider

@Path("/consulta")
public class ConsultaResource {

    private ConsultaBO consultaBO = new ConsultaBO();

    // Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON) // único produces
    public ArrayList<Consulta> selecionarRs() throws ClassNotFoundException, SQLException, SQLException {
        return  (ArrayList<Consulta>)  consultaBO.selecionarConsultaBo();
    }

    // Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Consulta consulta, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        consultaBO.inserirConsultaBo(consulta);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(consulta.getIdConsulta()));
        return Response.created(builder.build()).build();
    }
    // Atualizar
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRS(Consulta consulta, @PathParam("id") int id) throws SQLException, ClassNotFoundException {
        consultaBO.atualizarConsultaBo(consulta);
        return Response.ok().build();
    }

    // Deletar
    @DELETE
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("id") int id) throws SQLException, ClassNotFoundException {
        consultaBO.deletarConsultaBo(id);
        return Response.ok().build();
    }
}

