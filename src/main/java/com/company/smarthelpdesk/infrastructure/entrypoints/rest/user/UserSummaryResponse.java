package com.company.smarthelpdesk.infrastructure.entrypoints.rest.user;
import java.util.UUID;
public record UserSummaryResponse(
        UUID id,
        String fullName,
        String email
) {
}