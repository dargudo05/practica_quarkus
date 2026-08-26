package org.acme.Persona.service;

import org.acme.Persona.Persona;
import org.acme.Persona.dto.SavePersonaDTO;
import org.acme.Persona.repository.PersonaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public Persona findOne(Long id) {
        return personaRepository.findById(id);
    }

    public Persona findByCedula(String cedula) {
        return personaRepository.findByCedula(cedula);
    }

    @Transactional
    public Persona save(SavePersonaDTO personaDTO) {
        Persona persona = findOne(personaDTO.id());
        if(persona == null) persona = new Persona();
        persona.setNombre(personaDTO.nombre());
        persona.setApellido(personaDTO.apellido());
        persona.setCedula(personaDTO.cedula());
        persona.setCorreo(personaDTO.correo());
        persona.setFechaNacimiento(personaDTO.fechaNacimiento());     
        
        personaRepository.persist(persona);

        return persona;
    }

}
