package org.acme.Cancion.entity;

import java.time.LocalDate;
import java.util.List;

import org.acme.Artista.entity.Artista;
import org.acme.Common.Base;
import org.acme.Genero.Entity.Genero;
import org.acme.Genero.Entity.GeneroCancion;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "canciones")
public class Cancion extends Base {

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "genero", nullable = false)
    private Long generoId;

    @JsonManagedReference
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "genero", insertable = false, updatable = false)
    private Genero genero;

    @JsonBackReference
    @OneToMany(mappedBy = "canciones", fetch = FetchType.LAZY)
    List<GeneroCancion> generos;

    @Column(name = "fecha_lanzamiento", nullable = false)
    private LocalDate fechaLanzamiento;

    @Column(name = "artista", nullable = false)
    private Long artistaId;

    @JsonManagedReference
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "artista", insertable = false, updatable = false)
    private Artista artista;
}
