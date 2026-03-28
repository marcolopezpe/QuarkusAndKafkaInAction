package pe.marcolopez.apps.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record VoteResponse(
    String status,
    UUID voteId,
    LocalDateTime processedAt
) {
}
