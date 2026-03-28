package pe.marcolopez.apps.service.kafka;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.jboss.logging.Logger;
import pe.marcolopez.apps.avro.VoteEvent;
import pe.marcolopez.apps.mapper.VoteLogMapper;
import pe.marcolopez.apps.model.entity.VoteLogEntity;
import pe.marcolopez.apps.model.entity.VoteTotalEntity;
import pe.marcolopez.apps.repository.VoteLogRepository;
import pe.marcolopez.apps.repository.VoteTotalRepository;
import pe.marcolopez.apps.service.VoteService;

import java.time.LocalDateTime;
import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class VoteKafkaServiceConsumer implements VoteService {

  private static final Logger LOGGER = Logger.getLogger(VoteKafkaServiceConsumer.class);

  @Inject
  VoteLogRepository voteLogRepository;
  @Inject
  VoteTotalRepository voteTotalRepository;
  @Inject
  VoteLogMapper voteLogMapper;

  @Override
  @Incoming("votes")
  public CompletionStage<Void> processVoteEvent(Message<VoteEvent> voteEvent) {
    VoteEvent event = voteEvent.getPayload();
    LOGGER.infof("Processing vote event: %s", voteEvent.getPayload());

    return Panache.withTransaction(() ->
            voteLogRepository
                .existsByVoterIdAndPollId(
                    event.getVoterId(),
                    event.getPollId()
                )
                .flatMap(exists -> {
                  if (exists) {
                    LOGGER.warnf(
                        "Duplicate vote detected for voterId=%s and pollId=%s. Skipping.",
                        event.getVoterId(),
                        event.getPollId()
                    );
                    return Uni.createFrom().voidItem();
                  }

                  var voteLog = voteLogMapper.toEntity(event);
                  voteLog.setStatus("CONFIRMED");
                  voteLog.setProcessedAt(LocalDateTime.now());

                  Uni<Void> persistVoteLog = voteLogRepository
                      .persist(voteLog)
                      .replaceWithVoid();

                  Uni<Void> updateVoteTotal =
                      voteTotalRepository
                          .findByPollIdAndOptionId(
                              event.getPollId(),
                              event.getOptionId()
                          )
                          .flatMap(existing -> {
                            if (existing != null) {
                              existing.setTotal(existing.getTotal() + 1);
                              existing.setUpdatedAt(LocalDateTime.now());
                              return voteTotalRepository.persist(existing);
                            } else {
                              VoteTotalEntity newVoteTotal = new VoteTotalEntity();
                              newVoteTotal.setPollId(event.getPollId());
                              newVoteTotal.setOptionId(event.getOptionId());
                              newVoteTotal.setTotal(1);
                              newVoteTotal.setCreatedAt(LocalDateTime.now());
                              return voteTotalRepository.persist(newVoteTotal);
                            }
                          })
                          .replaceWithVoid();

                  return persistVoteLog.chain(() -> updateVoteTotal);
                })
        )
        .call(() -> Uni.createFrom().completionStage(voteEvent.ack()))
        .onFailure().recoverWithUni(err ->
            Panache.withTransaction(() ->
                    voteLogRepository.findByVoteId(event.getVoteId())
                        .invoke(voteLog -> {
                          if (voteLog != null) {
                            voteLog.setStatus("ERROR");
                            voteLog.setErrorMessage(err.getMessage());
                            voteLog.setProcessedAt(LocalDateTime.now());
                          }
                        })
                        .replaceWithVoid()
                )
                .chain(() -> Uni.createFrom().failure(err))
        )
        .replaceWithVoid()
        .subscribeAsCompletionStage();
  }
}
