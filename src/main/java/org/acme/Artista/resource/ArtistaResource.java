package org.acme.Artista.resource;

import org.acme.Artista.dto.SaveArtistaDTO;
import org.acme.Artista.entity.Artista;
import org.acme.Artista.service.ArtistaService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/artista")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ArtistaResource {

    @Inject
    private ArtistaService artistaService;

    @GET
    @RolesAllowed({"USER", "ADMIN"})
    public Response obtenerTodos() {
        return Response.ok(artistaService.findAll()).build();
    }

    @Path("/{id}")
    @GET
    @RolesAllowed({"USER", "ADMIN"})
    public Response obtenerUno(@PathParam("id") Long id) {
        Artista artista = artistaService.findOne(id);
        return artista == null ? Response.status(Response.Status.NOT_FOUND).build() : Response.ok(artista).build();
    }

    @Path("/crear")
    @POST
    @RolesAllowed({"ADMIN"})
    public Response guardar(SaveArtistaDTO artistaDTO) {
        return Response.status(Response.Status.CREATED).entity(artistaService.save(artistaDTO)).build();
    }

    @Path("/{id}")
    @DELETE
    @RolesAllowed("ADMIN")
    public Response eliminar(@PathParam("id") Long id) {
        artistaService.eliminar(id);
        return Response.noContent().build();
    }
}
