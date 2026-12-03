package com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket;
import java.time.Instant;
import java.util.UUID;
public record TicketDetailResponse(
        UUID id,
        UUID requesterId,
        UUID categoryId,
        String subject,
        String description,
        String priority,
        String status,
        Instant createdAt,
        Instant updatedAt
) {
}