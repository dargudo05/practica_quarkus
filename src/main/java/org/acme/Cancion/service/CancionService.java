package org.acme.Cancion.service;

import org.acme.Cancion.dto.SaveCancionDTO;
import org.acme.Cancion.entity.Cancion;
import org.acme.Cancion.repository.CancionRepository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CancionService {

    @Inject
    private CancionRepository cancionRepository;

    public Cancion findOne(Long id) {
        return cancionRepository.findById(id);
    }

    public Cancion findByNombre(String nombre) {
        return cancionRepository.findByNombre(nombre);
    }

    public List<Cancion> findAll() {
        return cancionRepository.listAll();
    }

    @Transactional
    public Cancion save(SaveCancionDTO cancionDTO) {
        Cancion cancion = findOne(cancionDTO.id());
        if(cancion == null) cancion = new Cancion();
        cancion.setNombre(cancionDTO.nombre());
        cancion.setArtistaId(cancionDTO.artistaId());
        cancion.setGeneroId(cancionDTO.generoId());
        cancion.setFechaLanzamiento(cancionDTO.fechaLanzamiento());     
        
        cancionRepository.persist(cancion);

        return cancion;
    }

    @Transactional
    public void eliminar(Long id) {
        cancionRepository.delete(id);
    }
}
