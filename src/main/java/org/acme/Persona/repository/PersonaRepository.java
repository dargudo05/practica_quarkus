package org.acme.Persona.repository;

import org.acme.Persona.Persona;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonaRepository implements PanacheRepository<Persona> {

    public Persona findByKeycloakUserId(String keycloakUserId) {
        return find("keycloakUserId", keycloakUserId).firstResult();
    }

    public Persona findByCedula(String cedula) {
        return find("cedula", cedula).firstResult();
    }

    public Persona findByCorreo(String correo) {
        return find("correo", correo).firstResult();
    }
}
