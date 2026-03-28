package pe.marcolopez.apps.mapper;

import org.mapstruct.Mapper;
import pe.marcolopez.apps.avro.VoteEvent;
import pe.marcolopez.apps.dto.request.VoteRequest;

@Mapper(componentModel = "jakarta")
public interface VoteMapper {

  VoteEvent toEvent(VoteRequest voteRequest);
}
