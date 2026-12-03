package com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.mapper;
import com.company.smarthelpdesk.domain.model.user.User;
import com.company.smarthelpdesk.domain.model.user.RoleName;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.UserSummaryResponse;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.UserDetailResponse;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
public final class UserRestMapper {
    private UserRestMapper() {
    }
    public static UserSummaryResponse toSummary(User user) {
        Objects.requireNonNull(user, "User is required");
        return new UserSummaryResponse(
                user.getId().value(),
                user.getFullName().value(),
                user.getEmail().value()
        );
    }
    public static UserDetailResponse toDetail(User user) {
        Objects.requireNonNull(user, "User is required");
        Set<String> roles = user.getRoles()
                .stream()
                .map(RoleName::name)
                .collect(Collectors.toSet());
        return new UserDetailResponse(
                user.getId().value(),
                user.getFullName().value(),
                user.getEmail().value(),
                roles,
                user.isActive()
        );
    }
}
