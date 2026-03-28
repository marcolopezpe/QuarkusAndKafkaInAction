package pe.marcolopez.apps.resources;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import pe.marcolopez.apps.dto.response.VoteResponse;
import pe.marcolopez.apps.dto.response.VoteTotalResponse;
import pe.marcolopez.apps.service.VoteService;

import java.util.List;
import java.util.UUID;

@Path("/api/results/votes")
public class VoteResultsResource {

  @Inject
  VoteService voteService;

  @GET
  @Path("/{voteId}/status")
  public Uni<VoteResponse> getVoteStatus(@PathParam("voteId") String voteId) {
    return voteService.getVoteStatus(UUID.fromString(voteId));
  }

  @GET
  @Path("/{pollId}/totals")
  public Uni<List<VoteTotalResponse>> getVoteTotal(@PathParam("pollId") String pollId) {
    return voteService.getVoteTotal(pollId);
  }

  @GET
  @Path("/validate")
  public Uni<VoteResponse> validate(@QueryParam("voterId") String voterId, @QueryParam("pollId") String pollId) {
    return voteService.validate(voterId, pollId);
  }
}
