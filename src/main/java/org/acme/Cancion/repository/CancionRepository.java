package org.acme.Cancion.repository;

import org.acme.Cancion.entity.Cancion;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CancionRepository implements PanacheRepository<Cancion> {

    public Cancion findById(Long id) {
        return find("id", id).firstResult();
    }

    public Cancion findByNombre(String nombre) {
        return find("nombre", nombre).firstResult();
    }

    public void save(Cancion cancion) {
        persist(cancion);
    }

    public void delete(Long id) {
        update("estado = true where id = ?1", id);
    }
}

