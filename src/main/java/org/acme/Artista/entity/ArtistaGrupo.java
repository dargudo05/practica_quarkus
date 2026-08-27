package org.acme.Artista.entity;

import java.util.List;

import org.acme.Common.Base;
import org.acme.Persona.Persona;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "artista", insertable = false, updatable = false)
    private Artista artista;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "artista_grupo_persona",
        joinColumns = @JoinColumn(name = "artista_grupo"),
        inverseJoinColumns = @JoinColumn(name = "persona")
    )
    private List<Persona> personas;
}
