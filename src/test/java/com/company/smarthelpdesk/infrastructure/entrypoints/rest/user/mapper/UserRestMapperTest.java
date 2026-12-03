package com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.mapper;
import com.company.smarthelpdesk.domain.model.user.User;
import com.company.smarthelpdesk.domain.valueobject.UserId;
import com.company.smarthelpdesk.domain.valueobject.FullName;
import com.company.smarthelpdesk.domain.valueobject.EmailAddress;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.UserSummaryResponse;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.user.UserDetailResponse;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import com.company.smarthelpdesk.domain.model.user.RoleName;
class UserRestMapperTest {
    private User createUser() {
        return new User(
                new UserId(UUID.randomUUID()),
                new FullName("Ana Maria Lopez"),
                new EmailAddress("ana@example.com")
        );
    }
    @Test
    void shouldMapUserToSummary() {
        User user = createUser();
        UserSummaryResponse response =
                UserRestMapper.toSummary(user);
        assertNotNull(response);
        assertEquals(user.getId().value(), response.id());
        assertEquals("Ana Maria Lopez", response.fullName());
        assertEquals("ana@example.com", response.email());
        // El resumen no debe exponer roles.
        assertEquals(3,
                UserSummaryResponse.class
                        .getRecordComponents().length);
    }
    @Test
    void shouldMapUserToDetail() {
        User user = createUser();
        UserDetailResponse response =
                UserRestMapper.toDetail(user);
        assertNotNull(response);
        assertEquals(user.getId().value(), response.id());
        assertEquals("Ana Maria Lopez", response.fullName());
        assertEquals("ana@example.com", response.email());
        assertTrue(response.roles().isEmpty());
        assertTrue(response.active());
    }
    @Test
    void shouldMapInactiveUser() {
        User user = createUser();
        user.deactivate();
        UserDetailResponse response =
                UserRestMapper.toDetail(user);
        assertFalse(response.active());
    }
    @Test
    void shouldRejectNullUser() {
        assertThrows(
                NullPointerException.class,
                () -> UserRestMapper.toSummary(null)
        );
        assertThrows(
                NullPointerException.class,
                () -> UserRestMapper.toDetail(null)
        );
    }

    @Test
    void shouldMapUserWithAssignedRole() {
        User user = createUser();
        user.assignRole(RoleName.ADMIN);
        UserDetailResponse response =
                UserRestMapper.toDetail(user);
        assertTrue(response.roles().contains("ADMIN"));
        assertEquals(1, response.roles().size());
    }
}