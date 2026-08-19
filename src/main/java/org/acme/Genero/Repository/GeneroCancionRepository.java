package org.acme.Genero.Repository;

import java.util.List;

import org.acme.Genero.Entity.GeneroCancion;

import io.quarkus.hibernate.orm.panache.PanacheRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GeneroCancionRepository implements PanacheRepository<GeneroCancion> {

    public List<GeneroCancion> findAllGenerosByCancionId(Long id) {
        return find("cancionId", id).list();
    }

}