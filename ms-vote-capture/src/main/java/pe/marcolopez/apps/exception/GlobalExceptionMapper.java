package pe.marcolopez.apps.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;
import java.time.Instant;
import java.util.Map;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

  private static final Logger LOGGER = Logger.getLogger(GlobalExceptionMapper.class);

  @Override
  public Response toResponse(Exception exception) {
    LOGGER.errorf("Exception occurred: %s", exception.getMessage(), exception);

    Map<String, Object> body = Map.of(
        "timestamp", Instant.now().toString(),
        "status", 500,
        "error", "Internal Server Error",
        "message", exception.getMessage()
    );

    return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
        .entity(body)
        .build();
  }
}