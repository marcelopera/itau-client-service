package br.com.truta.services;

import java.time.LocalDateTime;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import br.com.truta.clients.CompraClient;
import br.com.truta.models.ClientesEntity;
import br.com.truta.models.RequisicaoAdesaoCliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class ClientesService {
    
    @Inject
    @RestClient
    CompraClient compraClient;

    @Inject
    Logger logger;

    public Response aderir(RequisicaoAdesaoCliente req) {
        ClientesEntity cliente = new ClientesEntity();
        cliente.nome = req.nome();
        cliente.email = req.email();
        cliente.cpf = req.cpf();
        cliente.valorMensal = req.valorMensal();
        cliente.ativo = true;
        cliente.dataAdesao = LocalDateTime.now();
        try {
            cliente.persist();
            return Response.ok().build();
        } catch (Exception e) {
            logger.error(e);
            return Response.serverError().build();
        }
    }


    

}
