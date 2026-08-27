package org.acme.Common.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.quarkus.security.ForbiddenException;
import io.quarkus.security.UnauthorizedException;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.core.UriInfo;

public class GlobalExceptionHandler {

    private static final Logger LOG = Logger.getLogger(GlobalExceptionHandler.class);

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ErrorResponse(
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> details
    ) {}

    @ServerExceptionMapper
    public Response handleValidation(ConstraintViolationException ex, UriInfo uriInfo) {
        List<String> details = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .toList();

        return build(Status.BAD_REQUEST, "Error de validación en los datos.", uriInfo, details);
    }

    @ServerExceptionMapper
    public Response handleWebApplication(WebApplicationException ex, UriInfo uriInfo) {
        Status status = Status.fromStatusCode(ex.getResponse().getStatus());
        return build(status, ex.getMessage(), uriInfo, null);
    }

    @ServerExceptionMapper
    public Response handleUnauthorized(UnauthorizedException ex, UriInfo uriInfo) {
        return build(Status.UNAUTHORIZED, "No autenticado. Token requerido.", uriInfo, null);
    }

    @ServerExceptionMapper
    public Response handleForbidden(ForbiddenException ex, UriInfo uriInfo) {
        return build(Status.FORBIDDEN, "Acceso denegado. Permisos insuficientes.", uriInfo, null);
    }

    @ServerExceptionMapper
    public Response handleIllegalArgument(IllegalArgumentException ex, UriInfo uriInfo) {
        return build(Status.BAD_REQUEST, ex.getMessage(), uriInfo, null);
    }

    @ServerExceptionMapper
    public Response handleGeneral(Throwable ex, UriInfo uriInfo) {
        LOG.error("Error no controlado en " + uriInfo.getPath(), ex);
        return build(Status.INTERNAL_SERVER_ERROR, "Error interno en el servidor.", uriInfo, null);
    }

    private Response build(Status status, String message, UriInfo uriInfo, List<String> details) {
        ErrorResponse body = new ErrorResponse(
            LocalDateTime.now(),
            status.getStatusCode(),
            status.getReasonPhrase(),
            message,
            uriInfo.getPath(),
            details
        );
        return Response.status(status).type(MediaType.APPLICATION_JSON).entity(body).build();
    }
}