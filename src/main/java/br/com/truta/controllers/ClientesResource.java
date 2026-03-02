package br.com.truta.controllers;

import br.com.truta.models.RequisicaoAdesaoCliente;
import br.com.truta.services.ClientesService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/v1/api/clientes")
public class ClientesResource {

    @Inject
    ClientesService clientesService;


    @POST
    @Path("/adesao")
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response criarAdesao(RequisicaoAdesaoCliente req) {
        return clientesService.aderir(req);
    }
}
