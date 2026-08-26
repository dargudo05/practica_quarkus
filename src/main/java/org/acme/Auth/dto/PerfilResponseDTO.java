package org.acme.Auth.dto;

import java.util.Set;

import org.acme.Persona.Persona;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PerfilResponseDTO(
    String username,
    Set<String> roles,
    Long userId,
    Long personaId,
    Persona persona
) {
}
