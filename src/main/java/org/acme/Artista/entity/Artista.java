package org.acme.Artista.entity;

import java.util.List;

import org.acme.Common.Base;
import org.acme.Genero.Entity.GeneroArtista;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "artista")
public class Artista extends Base {

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @JsonBackReference
    @OneToMany(mappedBy = "artista", fetch = FetchType.LAZY)
    private List<GeneroArtista> generos;

    @JsonBackReference
    @OneToMany(mappedBy = "artista", fetch = FetchType.LAZY)
    private List<ArtistaGrupo> grupos;

    @JsonBackReference
    @OneToMany(mappedBy = "artista", fetch = FetchType.LAZY)
    private List<ArtistaSolista> solistas;

}

