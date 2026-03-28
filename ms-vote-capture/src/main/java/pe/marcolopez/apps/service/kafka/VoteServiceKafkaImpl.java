package pe.marcolopez.apps.service.kafka;

import io.smallrye.mutiny.Uni;
import io.smallrye.reactive.messaging.MutinyEmitter;
import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.jboss.logging.Logger;
import pe.marcolopez.apps.avro.VoteEvent;
import pe.marcolopez.apps.dto.request.VoteRequest;
import pe.marcolopez.apps.mapper.VoteMapper;
import pe.marcolopez.apps.service.VoteService;
import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class VoteServiceKafkaImpl implements VoteService {

  private static final Logger LOGGER = Logger.getLogger(VoteServiceKafkaImpl.class);

  @Channel("votes-emitter")
  MutinyEmitter<VoteEvent> emitter;

  @Inject
  VoteMapper voteMapper;

  @Override
  public Uni<String> sendVote(VoteRequest voteRequest) {
    String voteId = UUID.randomUUID().toString();

    var voteEvent = voteMapper.toEvent(voteRequest);
    voteEvent.setVoteId(voteId);
    voteEvent.setVotedAt(LocalDateTime.now().toString());

    var message = Message.of(voteEvent).addMetadata(
        OutgoingKafkaRecordMetadata.builder()
            .withKey(voteId)
            .build()
    );

    LOGGER.infof("Sending vote event %s to Kafka", voteEvent);

    return emitter.sendMessage(message)
        .replaceWith(voteId);
  }
}
