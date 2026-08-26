package org.acme.Genero.Entity;

import java.util.List;

import org.acme.Common.Base;

import com.fasterxml.jackson.annotation.JsonManagedReference;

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
@Table(name = "genero")
public class Genero extends Base {

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @JsonManagedReference
    @OneToMany(mappedBy = "genero", fetch = FetchType.LAZY)
    private List<GeneroCancion> canciones;

    @JsonManagedReference
    @OneToMany(mappedBy = "genero", fetch = FetchType.LAZY)
    private List<GeneroArtista> artistaGenero;

}
