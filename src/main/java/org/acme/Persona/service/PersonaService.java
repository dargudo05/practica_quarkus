package org.acme.Persona.service;

import org.acme.Persona.Persona;
import org.acme.Persona.dto.SavePersonaDTO;
import org.acme.Persona.repository.PersonaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public Persona findOne(Long id) {
        return personaRepository.findById(id);
    }

    public Persona findByKeycloakUserId(String keycloakUserId) {
        return personaRepository.findByKeycloakUserId(keycloakUserId);
    }

    public Persona findByCedula(String cedula) {
        return personaRepository.findByCedula(cedula);
    }

    public Persona findByCorreo(String correo) {
        return personaRepository.findByCorreo(correo);
    }

    @Transactional
    public Persona completarPerfil(SavePersonaDTO dto, String keycloakUserId) {
        Persona personaExistente = personaRepository.findByKeycloakUserId(keycloakUserId);
        if (personaExistente != null) {
            throw new WebApplicationException("El usuario ya tiene un perfil de Persona registrado en el sistema.", Response.Status.CONFLICT);
        }

        Persona personaPorCedula = personaRepository.findByCedula(dto.cedula());
        if (personaPorCedula != null) {
            throw new WebApplicationException("La cédula '" + dto.cedula() + "' ya pertenece a otra persona.", Response.Status.CONFLICT);
        }

        Persona personaPorCorreo = personaRepository.findByCorreo(dto.correo());
        if (personaPorCorreo != null) {
            throw new WebApplicationException("El correo '" + dto.correo() + "' ya pertenece a otra persona.", Response.Status.CONFLICT);
        }

        Persona persona = new Persona();
        persona.setKeycloakUserId(keycloakUserId);
        persona.setNombre(dto.nombre());
        persona.setApellido(dto.apellido());
        persona.setCedula(dto.cedula());
        persona.setCorreo(dto.correo());
        persona.setFechaNacimiento(dto.fechaNacimiento());

        personaRepository.persist(persona);
        return persona;
    }

    @Transactional
    public Persona save(SavePersonaDTO personaDTO) {
        Persona persona = personaDTO.id() != null ? findOne(personaDTO.id()) : null;
        if (persona == null) {
            persona = new Persona();
        }

        Persona personaPorCedula = personaRepository.findByCedula(personaDTO.cedula());
        if (personaPorCedula != null && (persona.getId() == null || !personaPorCedula.getId().equals(persona.getId()))) {
            throw new WebApplicationException("La cédula '" + personaDTO.cedula() + "' ya se encuentra registrada.", Response.Status.CONFLICT);
        }

        Persona personaPorCorreo = personaRepository.findByCorreo(personaDTO.correo());
        if (personaPorCorreo != null && (persona.getId() == null || !personaPorCorreo.getId().equals(persona.getId()))) {
            throw new WebApplicationException("El correo '" + personaDTO.correo() + "' ya se encuentra registrado.", Response.Status.CONFLICT);
        }

        persona.setNombre(personaDTO.nombre());
        persona.setApellido(personaDTO.apellido());
        persona.setCedula(personaDTO.cedula());
        persona.setCorreo(personaDTO.correo());
        persona.setFechaNacimiento(personaDTO.fechaNacimiento());

        personaRepository.persist(persona);
        return persona;
    }
}
