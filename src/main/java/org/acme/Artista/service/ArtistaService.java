package org.acme.Artista.service;

import java.util.List;

import org.acme.Artista.dto.SaveArtistaDTO;
import org.acme.Artista.entity.Artista;
import org.acme.Artista.repository.ArtistaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ArtistaService {

    @Inject
    private ArtistaRepository artistaRepository;

    public Artista findOne(Long id) {
        return artistaRepository.findById(id);
    }

    public Artista findByNombre(String nombre) {
        return artistaRepository.findByNombre(nombre);
    }

    public List<Artista> findAll() {
        return artistaRepository.listAll();
    }

    @Transactional
    public Artista save(SaveArtistaDTO artistaDTO) {
        Artista artista = findOne(artistaDTO.id());
        if(artista == null) artista = new Artista();
        
        artista.setNombre(artistaDTO.nombre());
        artista.setDescripcion(artistaDTO.descripcion());   
        
        artistaRepository.persist(artista);

        return artista;
    }

    @Transactional
    public void eliminar(Long id) {
        artistaRepository.delete(id);
    }
}
