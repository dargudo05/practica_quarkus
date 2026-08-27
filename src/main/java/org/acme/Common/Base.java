package org.acme.Common;

import java.time.LocalDateTime;

import org.eclipse.microprofile.jwt.JsonWebToken;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Data
@MappedSuperclass
public class Base {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuario_creacion", updatable = false)
    private String usuarioCreacion;

    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        if (this.fechaCreacion == null) {
            this.fechaCreacion = now;
        }
        if (this.usuarioCreacion == null) {
            this.usuarioCreacion = getCurrentUsername();
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.fechaModificacion = LocalDateTime.now();
        this.usuarioModificacion = getCurrentUsername();
    }

    private String getCurrentUsername() {
        try {
            JsonWebToken jwt = CDI.current().select(JsonWebToken.class).get();
            if (jwt != null) {
                if (jwt.getName() != null && !jwt.getName().isBlank()) {
                    return jwt.getName();
                }
                String preferredUsername = jwt.getClaim("preferred_username");
                if (preferredUsername != null && !preferredUsername.isBlank()) {
                    return preferredUsername;
                }
                String subject = jwt.getSubject();
                if (subject != null && !subject.isBlank()) {
                    return subject;
                }
            }
        } catch (Exception ignored) {
        }

        try {
            SecurityIdentity identity = CDI.current().select(SecurityIdentity.class).get();
            if (identity != null && identity.getPrincipal() != null && !identity.isAnonymous()) {
                return identity.getPrincipal().getName();
            }
        } catch (Exception ignored) {
        }

        return "SYSTEM";
    }
}
