package org.acme.Cancion.resource;

import java.util.List;

import org.acme.Cancion.dto.SaveCancionDTO;
import org.acme.Cancion.entity.Cancion;
import org.acme.Cancion.service.CancionService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/cancion")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CancionResource {

	@Inject
	CancionService cancionService;

	@GET
	@RolesAllowed({"USER", "ADMIN"})
	public List<Cancion> obtenerTodos() {
		return cancionService.findAll();
	}

	@GET
	@Path("/{id}")
	@RolesAllowed({"USER", "ADMIN"})
	public Response buscarPorId(@PathParam("id") Long id) {
		Cancion cancion = cancionService.findOne(id);
		return cancion == null
				? Response.status(Response.Status.NOT_FOUND).build()
				: Response.ok(cancion).build();
	}

	@GET
	@Path("/nombre/{nombre}")
	@RolesAllowed({"USER", "ADMIN"})
	public Response buscarPorNombre(@PathParam("nombre") String nombre) {
		Cancion cancion = cancionService.findByNombre(nombre);
		return cancion == null
				? Response.status(Response.Status.NOT_FOUND).build()
				: Response.ok(cancion).build();
	}

	@POST
	@RolesAllowed("ADMIN")
	public Response guardar(SaveCancionDTO cancionDTO) {
		Cancion cancion = cancionService.save(cancionDTO);
		return Response.status(Response.Status.CREATED).entity(cancion).build();
	}

	@DELETE
	@Path("/{id}")
	@RolesAllowed("ADMIN")
	public Response eliminar(@PathParam("id") Long id) {
		cancionService.eliminar(id);
		return Response.noContent().build();
	}
}
