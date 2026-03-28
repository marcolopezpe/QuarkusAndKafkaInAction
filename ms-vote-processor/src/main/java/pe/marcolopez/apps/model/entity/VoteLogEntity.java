package pe.marcolopez.apps.model.entity;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_votes_log", schema = "public")
public class VoteLogEntity extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private UUID id;

  @Column(name = "vote_id", nullable = false)
  private UUID voteId;

  @Column(name = "voter_id", nullable = false)
  private String voterId;

  @Column(name = "poll_id", nullable = false)
  private String pollId;

  @Column(name = "option_id", nullable = false)
  private String optionId;

  @Column(name = "voted_at", nullable = false)
  private LocalDateTime votedAt;

  @Column(name = "status", nullable = false)
  private String status;

  @Column(name = "error_message")
  private String errorMessage;

  @Column(name = "processed_at")
  private LocalDateTime processedAt;

  public VoteLogEntity() {
  }

  public UUID getId() {
    return id;
  }

  public VoteLogEntity setId(UUID id) {
    this.id = id;
    return this;
  }

  public String getVoterId() {
    return voterId;
  }

  public VoteLogEntity setVoterId(String voterId) {
    this.voterId = voterId;
    return this;
  }

  public String getPollId() {
    return pollId;
  }

  public VoteLogEntity setPollId(String pollId) {
    this.pollId = pollId;
    return this;
  }

  public String getOptionId() {
    return optionId;
  }

  public VoteLogEntity setOptionId(String optionId) {
    this.optionId = optionId;
    return this;
  }

  public LocalDateTime getVotedAt() {
    return votedAt;
  }

  public VoteLogEntity setVotedAt(LocalDateTime votedAt) {
    this.votedAt = votedAt;
    return this;
  }

  public UUID getVoteId() {
    return voteId;
  }

  public void setVoteId(UUID voteId) {
    this.voteId = voteId;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getErrorMessage() {
    return errorMessage;
  }

  public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
  }

  public LocalDateTime getProcessedAt() {
    return processedAt;
  }

  public void setProcessedAt(LocalDateTime processedAt) {
    this.processedAt = processedAt;
  }
}
