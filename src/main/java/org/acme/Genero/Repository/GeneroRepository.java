package org.acme.Genero.Repository;

import java.util.List;

import org.acme.Genero.Entity.Genero;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GeneroRepository implements PanacheRepository<Genero> {

    public List<Genero> findGenerosByCancion(Long cancionId) {
        return find("SELECT g FROM Genero g JOIN g.canciones gc WHERE gc.cancionId = ?1", cancionId).list();
    }
}