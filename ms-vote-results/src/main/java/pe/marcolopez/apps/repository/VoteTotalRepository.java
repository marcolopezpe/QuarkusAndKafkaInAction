package pe.marcolopez.apps.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import pe.marcolopez.apps.model.entity.VoteTotalEntity;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class VoteTotalRepository implements PanacheRepositoryBase<VoteTotalEntity, UUID> {

  public Uni<VoteTotalEntity> findByPollIdAndOptionId(String pollId, String optionId) {
    return find("pollId = ?1 and optionId = ?2", pollId, optionId).firstResult();
  }

  public Uni<List<VoteTotalEntity>> findByPollId(String pollId) {
    return find("pollId = ?1", pollId).list();
  }
}
