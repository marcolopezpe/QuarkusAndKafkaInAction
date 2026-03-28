package pe.marcolopez.apps.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import pe.marcolopez.apps.model.entity.VoteLogEntity;
import java.util.Objects;
import java.util.UUID;

@ApplicationScoped
public class VoteLogRepository implements PanacheRepositoryBase<VoteLogEntity, UUID> {

  public Uni<Boolean> existsByVoterIdAndPollId(String voterId, String pollId) {
    return find("voterId = ?1 and pollId = ?2", voterId, pollId)
        .firstResult()
        .map(Objects::nonNull);
  }

  public Uni<VoteLogEntity> findByVoteId(String voteId) {
    return find("voteId = ?1", voteId).firstResult();
  }
}
