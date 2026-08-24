package org.acme.Auth.dto;

import java.time.LocalDate;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterDTO(
    @NotBlank(message = "El nombre de usuario es obligatorio")
    String username,

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 4, message = "La contraseña debe tener al menos 4 caracteres")
    String password,

    @Nullable
    String rol,

    @Nullable
    Long personaId,

    @Nullable
    String nombre,

    @Nullable
    String apellido,

    @Nullable
    String cedula,

    @Nullable
    String correo,

    @Nullable
    LocalDate fechaNacimiento
) {}
