package org.acme.Auth.service;

import java.time.Duration;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.acme.Persona.Usuario;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.smallrye.jwt.build.Jwt;
import io.smallrye.jwt.build.JwtClaimsBuilder;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TokenService {

    @ConfigProperty(name = "smallrye.jwt.new-token.issuer", defaultValue = "https://practica-quarkus.acme.org/issuer")
    String issuer;

    public String generateToken(Usuario usuario) {
        Set<String> roles = new HashSet<>(Collections.singletonList(usuario.getRol()));

        JwtClaimsBuilder claims = Jwt.issuer(issuer)
                .upn(usuario.getUsername())
                .subject(usuario.getUsername())
                .groups(roles)
                .claim("userId", usuario.getId())
                .expiresIn(Duration.ofHours(24));

        if (usuario.getPersonaId() != null) {
            claims.claim("personaId", usuario.getPersonaId());
        }

        return claims.sign();
    }
}
