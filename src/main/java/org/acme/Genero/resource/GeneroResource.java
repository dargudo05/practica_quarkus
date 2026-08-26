package org.acme.Genero.resource;

import java.util.List;

import org.acme.Cancion.entity.Cancion;
import org.acme.Genero.Entity.Genero;
import org.acme.Genero.service.GeneroService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("api/genero")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class GeneroResource {

    @Inject
    private GeneroService generoService;
    
    @GET
	@RolesAllowed({"USER", "ADMIN"})
	public List<Genero> listar() {
		return generoService.findAll();
	}

    @Path("/{id}")
    @RolesAllowed({"USER", "ADMIN"})
    public Response buscarPorId(@PathParam("id") Long id) {
        Genero genero = generoService.findOne(id);
		return genero == null
				? Response.status(Response.Status.NOT_FOUND).build()
				: Response.ok(genero).build();
    } 
}
