package pe.marcolopez.apps.mapper;

import org.apache.commons.lang3.StringUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import pe.marcolopez.apps.avro.VoteEvent;
import pe.marcolopez.apps.model.entity.VoteLogEntity;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Mapper(componentModel = "jakarta")
public interface VoteLogMapper {

  @Mapping(target = "votedAt", expression = "java(mapVotedAt(voteEvent.getVotedAt()))")
  VoteLogEntity toEntity(VoteEvent voteEvent);

  @Named("mapVotedAt")
  default LocalDateTime mapVotedAt(String votedAt) {
    return StringUtils.isBlank(votedAt) ? null : LocalDateTime.parse(votedAt);
  }
}
