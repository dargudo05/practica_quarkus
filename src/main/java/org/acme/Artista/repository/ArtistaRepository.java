package org.acme.Artista.repository;

import org.acme.Artista.entity.Artista;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ArtistaRepository implements PanacheRepository<Artista> {

    public Artista findById(Long id) {
        return find("id", id).firstResult();
    }

    public Artista findByNombre(String nombre) {
        return find("nombre", nombre).firstResult();
    }

    public void save(Artista artista) {
        persist(artista);
    }

    public void delete(Long id) {
        update("estado = true where id = ?1", id);
    }
}
