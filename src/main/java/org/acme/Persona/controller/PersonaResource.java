package org.acme.Persona.controller;

import java.util.Map;

import org.acme.Persona.Persona;
import org.acme.Persona.dto.SavePersonaDTO;
import org.acme.Persona.service.PersonaService;
import org.eclipse.microprofile.jwt.JsonWebToken;

import io.quarkus.security.Authenticated;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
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
    PersonaService personaService;

    @Inject
    JsonWebToken jwt;

    @GET
    @Path("/me")
    @Authenticated
    public Response miPerfil() {
        String keycloakUserId = jwt.getSubject();
        Persona persona = personaService.findByKeycloakUserId(keycloakUserId);

        if (persona == null) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity(Map.of(
                    "status", 404,
                    "message", "Perfil de Persona no completado para este usuario. Por favor realiza el onboarding en POST /api/persona/completar-perfil",
                    "keycloakUserId", keycloakUserId != null ? keycloakUserId : "",
                    "username", jwt.getName() != null ? jwt.getName() : ""
                ))
                .build();
        }
        return Response.ok(persona).build();
    }

    @POST
    @Path("/completar-perfil")
    @Authenticated
    public Response completarPerfil(@Valid SavePersonaDTO personaDTO) {
        String keycloakUserId = jwt.getSubject();
        Persona persona = personaService.completarPerfil(personaDTO, keycloakUserId);
        return Response.status(Response.Status.CREATED).entity(persona).build();
    }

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
    public Response guardar(@Valid SavePersonaDTO personaDTO) {
        Persona persona = personaService.save(personaDTO);
        return Response.status(Response.Status.CREATED).entity(persona).build();
    }
}
