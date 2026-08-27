package org.acme.Persona.controller;

import org.acme.Persona.Persona;
import org.acme.Persona.dto.SavePersonaDTO;
import org.acme.Persona.service.PersonaService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/persona")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PersonaResource {

    @Inject
    private PersonaService personaService;

    @GET
    @Path("/{id}")
    @RolesAllowed({"USER", "ADMIN"})
    public Response buscarPorId(@PathParam("id") Long id) {
		Persona persona = personaService.findOne(id);
		if (persona == null) {
			throw new NotFoundException("No se encontró la persona con ID: " + id);
		}
		return Response.ok(persona).build();
	}

    @POST
    @Path("/guardar")
    @RolesAllowed({"ADMIN"})
    public Response guardar(SavePersonaDTO personaDTO) {
        Persona persona = personaService.save(personaDTO);
		return Response.status(Response.Status.CREATED).entity(persona).build();
	}
}
