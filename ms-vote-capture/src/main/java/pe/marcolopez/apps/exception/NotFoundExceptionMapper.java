package pe.marcolopez.apps.exception;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.time.Instant;
import java.util.Map;

@Provider
public class NotFoundExceptionMapper implements ExceptionMapper<NotFoundException> {

  @Override
  public Response toResponse(NotFoundException exception) {
    Map<String, Object> body = Map.of(
        "timestamp", Instant.now().toString(),
        "status", 404,
        "error", "Not Found",
        "message", exception.getMessage()
    );

    return Response.status(Response.Status.NOT_FOUND)
        .entity(body)
        .build();
  }
}