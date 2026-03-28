package pe.marcolopez.apps.service;

import io.smallrye.mutiny.Uni;
import pe.marcolopez.apps.dto.request.VoteRequest;

public interface VoteService {

  Uni<String> sendVote(VoteRequest voteRequest);
}
