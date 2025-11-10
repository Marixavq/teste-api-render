package br.com.fiap;

import br.com.fiap.beans.Paciente;
import br.com.fiap.bo.PacienteBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;
import java.util.List;

@Path("/api/pacientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PacienteResource {

    private PacienteBO bo = new PacienteBO();

    public PacienteResource() throws SQLException, ClassNotFoundException {
    }

    @GET
    public Response list() {
        try {
            List<Paciente> lista = bo.listar();
            return Response.ok(lista).build();
        } catch (SQLException | ClassNotFoundException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("{cpf}")
    public Response getByCpf(@PathParam("cpf") String cpf) {
        try {
            Paciente p = bo.buscarPorCpf(cpf);
            if (p == null) return Response.status(Response.Status.NOT_FOUND).build();
            return Response.ok(p).build();
        } catch (SQLException | ClassNotFoundException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @POST
    public Response create(Paciente paciente) {
        try {
            String msg = bo.validarCadastro(paciente);
            return Response.status(Response.Status.CREATED).entity(msg).build();
        } catch (SQLException | ClassNotFoundException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @PUT
    public Response update(Paciente paciente) {
        try {
            bo.atualizar(paciente);
            return Response.ok().build();
        } catch (SQLException | ClassNotFoundException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("{cpf}")
    public Response delete(@PathParam("cpf") String cpf) {
        try {
            bo.deletar(cpf);
            return Response.noContent().build();
        } catch (SQLException | ClassNotFoundException e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
}
