package com.company.smarthelpdesk.infrastructure.entrypoints.rest.user;
import java.util.Set;
import java.util.UUID;
public record UserDetailResponse(
        UUID id,
        String fullName,
        String email,
        Set<String> roles,
        boolean active
) {
    public UserDetailResponse {
        roles = roles == null ? Set.of() : Set.copyOf(roles);
    }
}