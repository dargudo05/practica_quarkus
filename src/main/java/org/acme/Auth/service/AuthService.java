package org.acme.Auth.service;

import org.acme.Auth.dto.AuthResponseDTO;
import org.acme.Auth.dto.LoginDTO;
import org.acme.Auth.dto.PerfilResponseDTO;
import org.acme.Auth.dto.RegisterDTO;
import org.acme.Persona.Persona;
import org.acme.Persona.Usuario;
import org.acme.Persona.repository.PersonaRepository;
import org.acme.Persona.repository.UsuarioRepository;
import org.eclipse.microprofile.jwt.JsonWebToken;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class AuthService {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    PersonaRepository personaRepository;

    @Inject
    TokenService tokenService;

    @Transactional
    public AuthResponseDTO register(RegisterDTO registerDTO) {
        Usuario existingUser = usuarioRepository.findByUsername(registerDTO.username());
        if (existingUser != null) {
            throw new WebApplicationException(
                    Response.status(Response.Status.CONFLICT)
                            .entity("El nombre de usuario ya está registrado.")
                            .build()
            );
        }

        Persona personaPorId = null;
        if (registerDTO.personaId() != null) {
            personaPorId = personaRepository.findById(registerDTO.personaId());
            if (personaPorId == null) {
                throw new WebApplicationException(
                        Response.status(Response.Status.NOT_FOUND)
                                .entity("No se encontró la Persona con ID: " + registerDTO.personaId())
                                .build()
                );
            }

        }

        Persona personaPorCedula = registerDTO.cedula() != null && !registerDTO.cedula().isBlank()
            ? personaRepository.findByCedula(registerDTO.cedula())
            : null;
        Persona personaPorCorreo = registerDTO.correo() != null && !registerDTO.correo().isBlank()
            ? personaRepository.findByCorreo(registerDTO.correo())
            : null;

        if ((personaPorId != null && personaPorCedula != null
            && !personaPorId.getId().equals(personaPorCedula.getId()))
            || (personaPorId != null && personaPorCorreo != null
            && !personaPorId.getId().equals(personaPorCorreo.getId()))
            || (personaPorCedula != null && personaPorCorreo != null
            && !personaPorCedula.getId().equals(personaPorCorreo.getId()))) {
            throw new WebApplicationException(
                    Response.status(Response.Status.CONFLICT)
                    .entity("La cédula y el correo pertenecen a personas diferentes.")
                            .build()
            );
        }

        Persona personaExistente = personaPorId != null
            ? personaPorId
            : personaPorCedula != null ? personaPorCedula : personaPorCorreo;

        if (personaExistente != null && usuarioRepository.findByPersonaId(personaExistente.getId()) != null) {
            throw new WebApplicationException(
                Response.status(Response.Status.CONFLICT)
                    .entity("La Persona ya está asociada a un usuario.")
                    .build()
            );
        }

        Long personaId = null;

        //si se encontró persona asociada, la usa
        if (personaExistente != null) {
            personaId = personaExistente.getId();

        //sino, la crea de 0
        } else if (registerDTO.nombre() != null && !registerDTO.nombre().isBlank()) {
            Persona nuevaPersona = new Persona();
            nuevaPersona.setNombre(registerDTO.nombre());
            nuevaPersona.setApellido(registerDTO.apellido());
            nuevaPersona.setCedula(registerDTO.cedula());
            nuevaPersona.setCorreo(registerDTO.correo());
            nuevaPersona.setFechaNacimiento(registerDTO.fechaNacimiento());

            personaRepository.persist(nuevaPersona);
            personaId = nuevaPersona.getId();
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(registerDTO.username());
        usuario.setPassword(BcryptUtil.bcryptHash(registerDTO.password()));
        
        String rol = (registerDTO.rol() == null || registerDTO.rol().isBlank()) 
                ? "USER" 
                : registerDTO.rol().trim().toUpperCase();
        usuario.setRol(rol);
        usuario.setPersonaId(personaId);

        usuarioRepository.persist(usuario);

        String token = tokenService.generateToken(usuario);
        return new AuthResponseDTO(token, usuario.getUsername(), usuario.getRol(), usuario.getPersonaId());
    }

    public AuthResponseDTO login(LoginDTO loginDTO) {
        Usuario usuario = usuarioRepository.findByUsername(loginDTO.username());
        if (usuario == null || !BcryptUtil.matches(loginDTO.password(), usuario.getPassword())) {
            throw new WebApplicationException(
                    Response.status(Response.Status.UNAUTHORIZED)
                            .entity("Credenciales incorrectas: usuario o contraseña inválidos.")
                            .build()
            );
        }

        String token = tokenService.generateToken(usuario);
        return new AuthResponseDTO(token, usuario.getUsername(), usuario.getRol(), usuario.getPersonaId());
    }

    public Usuario findByUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public PerfilResponseDTO getPerfil(JsonWebToken jwt) {
        Usuario usuario = findByUsername(jwt.getName());
        Persona persona = usuario != null && usuario.getPersonaId() != null
                ? personaRepository.findById(usuario.getPersonaId())
                : null;

        return new PerfilResponseDTO(
            usuario.getUsername(),
            jwt.getGroups(),
            usuario.getId(),
            usuario.getPersonaId(),
            persona
        );
    }
}
