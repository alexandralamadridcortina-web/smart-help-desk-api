package com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket;
import java.time.Instant;
import java.util.UUID;
public record TicketSummaryResponse(
        UUID id,
        String subject,
        String priority,
        String status,
        Instant createdAt
) {
}