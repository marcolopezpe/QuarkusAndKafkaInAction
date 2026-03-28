package pe.marcolopez.apps.service;

import org.eclipse.microprofile.reactive.messaging.Message;
import pe.marcolopez.apps.avro.VoteEvent;

import java.util.concurrent.CompletionStage;

public interface VoteService {

  CompletionStage<Void> processVoteEvent(Message<VoteEvent> voteEvent);
}
