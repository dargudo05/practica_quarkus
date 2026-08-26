package org.acme.Persona;

import java.time.LocalDate;

import org.acme.Common.Base;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "persona")
public class Persona extends Base {

    @Column(name = "nombres", nullable = false)
    private String nombre;

    @Column(name = "apellidos", nullable = false)
    private String apellido;

    @Pattern(regexp = "\\d{10}")
    @Column(name = "cedula", nullable = false, unique = true)
    private String cedula;

    @Email
    @Column(name = "correo", nullable = false, unique = true)
    private String correo;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
}
