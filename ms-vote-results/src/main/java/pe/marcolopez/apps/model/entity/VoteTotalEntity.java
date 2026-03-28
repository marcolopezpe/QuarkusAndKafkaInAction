package pe.marcolopez.apps.model.entity;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_votes_total", schema = "public")
public class VoteTotalEntity extends PanacheEntityBase {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private UUID id;
  @Column(name = "poll_id", nullable = false)
  private String pollId;
  @Column(name = "option_id", nullable = false)
  private String optionId;
  @Column(name = "total", nullable = false)
  private Integer total;
  @Column(name = "created_at")
  private LocalDateTime createdAt;
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  public VoteTotalEntity() {
  }

  public UUID getId() {
    return id;
  }

  public VoteTotalEntity setId(UUID id) {
    this.id = id;
    return this;
  }

  public String getPollId() {
    return pollId;
  }

  public VoteTotalEntity setPollId(String pollId) {
    this.pollId = pollId;
    return this;
  }

  public String getOptionId() {
    return optionId;
  }

  public VoteTotalEntity setOptionId(String optionId) {
    this.optionId = optionId;
    return this;
  }

  public Integer getTotal() {
    return total;
  }

  public VoteTotalEntity setTotal(Integer total) {
    this.total = total;
    return this;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public VoteTotalEntity setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public VoteTotalEntity setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }
}
