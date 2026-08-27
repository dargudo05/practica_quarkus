package org.acme.Artista.dto;

import jakarta.annotation.Nullable;

public record SaveArtistaDTO(@Nullable Long id, String nombre, String descripcion) {}

