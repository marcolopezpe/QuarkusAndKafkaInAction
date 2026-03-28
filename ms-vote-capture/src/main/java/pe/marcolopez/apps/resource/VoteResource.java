package pe.marcolopez.apps.resource;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;
import pe.marcolopez.apps.dto.request.VoteRequest;
import pe.marcolopez.apps.service.VoteService;
import java.util.Map;

@Path("/api/votes")
public class VoteResource {

  private static final Logger LOGGER = Logger.getLogger(VoteResource.class);

  @Inject
  VoteService voteService;

  @POST
  public Uni<Response> sendVote(@Valid VoteRequest voteRequest) {
    LOGGER.infof("Sending vote %s to Kafka", voteRequest);
    return voteService.sendVote(voteRequest)
        .onItem().transform(voteId ->
            Response.accepted(
                Map.of(
                    "voteId", voteId,
                    "status", "ACCEPTED"
                )
            ).build()
        );
  }
}
