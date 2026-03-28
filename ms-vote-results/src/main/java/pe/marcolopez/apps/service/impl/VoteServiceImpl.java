package pe.marcolopez.apps.service.impl;

import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import pe.marcolopez.apps.dto.response.VoteResponse;
import pe.marcolopez.apps.dto.response.VoteTotalResponse;
import pe.marcolopez.apps.repository.VoteLogRepository;
import pe.marcolopez.apps.repository.VoteTotalRepository;
import pe.marcolopez.apps.service.VoteService;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@ApplicationScoped
public class VoteServiceImpl implements VoteService {

  @Inject
  VoteLogRepository voteLogRepository;
  @Inject
  VoteTotalRepository voteTotalRepository;

  @Override
  @WithTransaction
  public Uni<VoteResponse> getVoteStatus(UUID voteId) {
    return voteLogRepository.findByVoteId(voteId)
        .map(voteLog -> new VoteResponse(
            voteLog.getStatus(),
            voteLog.getVoteId(),
            voteLog.getProcessedAt()
        ));
  }

  @Override
  @WithTransaction
  public Uni<List<VoteTotalResponse>> getVoteTotal(String pollId) {
    return voteTotalRepository.findByPollId(pollId)
        .map(voteTotals -> voteTotals.stream()
            .map(voteTotal -> new VoteTotalResponse(
                voteTotal.getOptionId(),
                voteTotal.getTotal()
            ))
            .toList());
  }

  @Override
  @WithTransaction
  public Uni<VoteResponse> validate(String voterId, String pollId) {
    return voteLogRepository.existsByVoterIdAndPollId(voterId, pollId)
        .map(exists -> {
          if (exists) {
            return new VoteResponse("Already voted", null, null);
          } else {
            return new VoteResponse("Vote allowed", null, null);
          }
        });
  }
}
