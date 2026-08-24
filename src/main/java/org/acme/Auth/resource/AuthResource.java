package org.acme.Auth.resource;

import java.util.HashMap;
import java.util.Map;

import org.acme.Auth.dto.AuthResponseDTO;
import org.acme.Auth.dto.LoginDTO;
import org.acme.Auth.dto.RegisterDTO;
import org.acme.Auth.service.AuthService;
import org.acme.Persona.Persona;
import org.acme.Persona.Usuario;
import org.acme.Persona.repository.PersonaRepository;
import org.eclipse.microprofile.jwt.JsonWebToken;

import io.quarkus.security.Authenticated;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @Inject
    PersonaRepository personaRepository;

    @Inject
    JsonWebToken jwt;

    @POST
    @Path("/register")
    @PermitAll
    public Response register(@Valid RegisterDTO registerDTO) {
        AuthResponseDTO response = authService.register(registerDTO);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @POST
    @Path("/login")
    @PermitAll
    public Response login(@Valid LoginDTO loginDTO) {
        AuthResponseDTO response = authService.login(loginDTO);
        return Response.ok(response).build();
    }

    @GET
    @Path("/me")
    @Authenticated
    public Response perfil() {
        Map<String, Object> response = new HashMap<>();
        response.put("username", jwt.getName());
        response.put("roles", jwt.getGroups());
        response.put("issuer", jwt.getIssuer());
        response.put("userId", jwt.getClaim("userId"));
        response.put("personaId", jwt.getClaim("personaId"));
        response.put("expirationTime", jwt.getExpirationTime());

        Usuario usuario = authService.findByUsername(jwt.getName());
        if (usuario != null && usuario.getPersonaId() != null) {
            Persona persona = personaRepository.findById(usuario.getPersonaId());
            response.put("persona", persona);
        }

        return Response.ok(response).build();
    }
}
