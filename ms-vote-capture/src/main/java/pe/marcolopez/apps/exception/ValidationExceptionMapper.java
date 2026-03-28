package pe.marcolopez.apps.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

  @Override
  public Response toResponse(ConstraintViolationException exception) {
    List<Map<String, String>> violations = exception.getConstraintViolations().stream()
        .map(violation -> Map.of(
            "field", extractFieldName(violation),
            "message", violation.getMessage()
        ))
        .collect(Collectors.toList());

    Map<String, Object> responseBody = Map.of(
        "timestamp", Instant.now().toString(),
        "status", 400,
        "error", "Bad Request",
        "message", "Error de validación de campos",
        "violations", violations
    );

    return Response.status(Response.Status.BAD_REQUEST)
        .entity(responseBody)
        .build();
  }

  private String extractFieldName(ConstraintViolation<?> violation) {
    String path = violation.getPropertyPath().toString();
    // Si es nested como "create.arg0.nombre", se queda con el último segmento
    return path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
  }
}
