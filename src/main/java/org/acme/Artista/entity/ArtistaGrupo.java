package org.acme.Artista.entity;

import java.util.List;

import org.acme.Common.Base;
import org.acme.Persona.Persona;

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
@Table(name = "artista_grupo")
public class ArtistaGrupo extends Base {

    @Column(name = "artista", nullable = false)
    private Long artistaId;

    @JsonManagedReference
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "artista", insertable = false, updatable = false)
    private Artista artista;

    @JsonBackReference
    @OneToMany(mappedBy = "artistaGrupo", fetch = FetchType.LAZY)
    private List<Persona> personas;
}
