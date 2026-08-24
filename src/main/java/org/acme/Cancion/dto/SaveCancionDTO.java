package org.acme.Cancion.dto;

import java.time.LocalDate;

import jakarta.annotation.Nullable;

public record SaveCancionDTO (
    @Nullable
    Long id,
    String nombre,
    Long generoId,
    Long artistaId,
    LocalDate fechaLanzamiento
) {}
    
    

