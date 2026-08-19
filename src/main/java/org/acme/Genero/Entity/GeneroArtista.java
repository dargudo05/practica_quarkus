package org.acme.Genero.Entity;

import org.acme.Artista.entity.Artista;
import org.acme.Common.Base;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "genero_artista")
public class GeneroArtista extends Base {

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "genero", nullable = false)
    private Long generoId;
    
    @JsonManagedReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genero", insertable = false, updatable = false)
    private Genero genero;

    @Column(name = "artista", nullable = false)
    private Long artistaId;

    @JsonManagedReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artista", insertable = false, updatable = false)
    private Artista artista;

}

