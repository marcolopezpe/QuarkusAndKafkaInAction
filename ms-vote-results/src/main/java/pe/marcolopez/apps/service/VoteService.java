package pe.marcolopez.apps.service;

import io.smallrye.mutiny.Uni;
import pe.marcolopez.apps.dto.response.VoteResponse;
import pe.marcolopez.apps.dto.response.VoteTotalResponse;
import java.util.List;
import java.util.UUID;

public interface VoteService {

  Uni<VoteResponse> getVoteStatus(UUID voteId);

  Uni<List<VoteTotalResponse>> getVoteTotal(String pollId);

  Uni<VoteResponse> validate(String voterId, String pollId);
}
