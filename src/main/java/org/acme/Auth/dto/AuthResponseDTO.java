package org.acme.Auth.dto;

public record AuthResponseDTO(
    String token,
    String type,
    String username,
    String rol,
    Long personaId
) {
    public AuthResponseDTO(String token, String username, String rol, Long personaId) {
        this(token, "Bearer", username, rol, personaId);
    }
}
