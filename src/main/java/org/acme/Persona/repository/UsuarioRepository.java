package org.acme.Persona.repository;

import org.acme.Persona.Usuario;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UsuarioRepository implements PanacheRepository<Usuario> {

    public Usuario findByUsername(String username) {
        return find("username", username).firstResult();
    }

    public Usuario findByPersonaId(Long personaId) {
        return find("personaId", personaId).firstResult();
    }
}
