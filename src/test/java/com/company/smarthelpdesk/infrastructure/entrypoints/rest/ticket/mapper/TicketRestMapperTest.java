package com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.mapper;
import com.company.smarthelpdesk.domain.model.ticket.Ticket;
import com.company.smarthelpdesk.domain.model.ticket.TicketPriority;
import com.company.smarthelpdesk.domain.valueobject.TicketId;
import com.company.smarthelpdesk.domain.valueobject.UserId;
import com.company.smarthelpdesk.domain.valueobject.CategoryId;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.TicketDetailResponse;
import com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.TicketSummaryResponse;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
class TicketRestMapperTest {
    private Ticket createTicket() {
        return Ticket.open(
                new TicketId(UUID.randomUUID()),
                new UserId(UUID.randomUUID()),
                new CategoryId(UUID.randomUUID()),
                "Problema con impresora",
                "La impresora no imprime documentos",
                TicketPriority.HIGH
        );
    }
    @Test
    void shouldMapTicketToSummary() {
        Ticket ticket = createTicket();
        TicketSummaryResponse response =
                TicketRestMapper.toSummary(ticket);
        assertNotNull(response);
        assertEquals(ticket.getId().value(), response.id());
        assertEquals("Problema con impresora", response.subject());
        assertEquals("HIGH", response.priority());
        assertEquals("OPEN", response.status());
        assertEquals(ticket.getCreatedAt(), response.createdAt());
    }
    @Test
    void shouldMapTicketToDetail() {
        Ticket ticket = createTicket();
        TicketDetailResponse response =
                TicketRestMapper.toDetail(ticket);
        assertNotNull(response);
        assertEquals(ticket.getId().value(), response.id());
        assertEquals(
                ticket.getRequesterId().value(),
                response.requesterId()
        );
        assertEquals(
                ticket.getCategoryId().value(),
                response.categoryId()
        );
        assertEquals("Problema con impresora", response.subject());
        assertEquals(
                "La impresora no imprime documentos",
                response.description()
        );
        assertEquals("HIGH", response.priority());
        assertEquals("OPEN", response.status());
        assertEquals(ticket.getCreatedAt(), response.createdAt());
        assertEquals(ticket.getUpdatedAt(), response.updatedAt());
    }
    @Test
    void shouldRejectNullTicket() {
        assertThrows(
                NullPointerException.class,
                () -> TicketRestMapper.toSummary(null)
        );
        assertThrows(
                NullPointerException.class,
                () -> TicketRestMapper.toDetail(null)
        );
    }
}
