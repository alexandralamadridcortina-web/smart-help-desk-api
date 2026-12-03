package com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket;
import com.company.smarthelpdesk.domain.model.ticket.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;
public record CreateTicketRequest(
        @NotNull(message = "User ID is required")
        UUID userId,
        @NotNull(message = "Category ID is required")
        UUID categoryId,
        @NotBlank(message = "Subject is required")
        @Size(min = 3, max = 150,
                message = "Subject must contain between 3 and 150 characters")
        String subject,
        @NotBlank(message = "Description is required")
        @Size(max = 2000,
                message = "Description must not exceed 2000 characters")
        String description,
        @NotNull(message = "Priority is required")
        TicketPriority priority
) {
}