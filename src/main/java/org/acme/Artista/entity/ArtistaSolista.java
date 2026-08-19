package org.acme.Artista.entity;

import org.acme.Common.Base;
import org.acme.Persona.Persona;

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
@Table(name = "artista_solista")
public class ArtistaSolista extends Base {

    @Column(name = "artista", nullable = false)
    private Long artistaId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "artista", insertable = false, updatable = false)
    private Artista artista;

    @Column(name = "persona", nullable = false)
    private Long personaId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "persona", insertable = false, updatable = false)
    private Persona persona;

}
