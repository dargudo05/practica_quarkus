package org.acme.Genero.service;

import java.util.List;

import org.acme.Cancion.entity.Cancion;
import org.acme.Genero.Entity.Genero;
import org.acme.Genero.Repository.GeneroRepository;
import org.acme.Genero.dto.SaveGeneroDTO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GeneroService {

    @Inject
    private GeneroRepository generoRepository;

    public List<Genero> findAll() {
        return generoRepository.findAll().list();
    }
    
    public Genero findOne(Long id) {
        return generoRepository.findById(id);
    }
    public List<Genero> findGenerosByCancion(Long cancionId) {
        return generoRepository.findGenerosByCancion(cancionId);
    }

    public Genero save(SaveGeneroDTO generoDTO) {
        Genero genero = findOne(generoDTO.id());
        if(genero == null) genero = new Genero();
        genero.setNombre(generoDTO.nombre());

        generoRepository.persist(genero);
        return genero;
    }

}
