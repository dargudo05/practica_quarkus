package org.acme.Genero.Repository;

import java.util.List;

import org.acme.Genero.Entity.GeneroArtista;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GeneroArtistaRepository implements PanacheRepository<GeneroArtista> {

    public List<GeneroArtista> findAllGenerosByArtistaId(Long id) {
        return find("artistaId", id).list();
    }

}