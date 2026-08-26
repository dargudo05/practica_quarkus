package org.acme.Persona.dto;

import java.time.LocalDate;

import jakarta.annotation.Nullable;

public record SavePersonaDTO (
    @Nullable
    Long id,
    String nombre,
    String apellido,
    String cedula,
    String correo,
    LocalDate fechaNacimiento
) {}
    