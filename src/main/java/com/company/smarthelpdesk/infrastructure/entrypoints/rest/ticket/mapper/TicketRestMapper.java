package com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.mapper;

import com.company.smarthelpdesk.domain.model.ticket.Ticket;

import com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.TicketSummaryResponse;

import com.company.smarthelpdesk.infrastructure.entrypoints.rest.ticket.TicketDetailResponse;

import java.util.Objects;

public final class TicketRestMapper {

    private TicketRestMapper() {

    }

    public static TicketSummaryResponse toSummary(Ticket ticket) {

        Objects.requireNonNull(ticket, "Ticket is required");

        return new TicketSummaryResponse(

                ticket.getId().value(),

                ticket.getSubject(),

                ticket.getPriority().name(),

                ticket.getStatus().name(),

                ticket.getCreatedAt()

        );

    }

    public static TicketDetailResponse toDetail(Ticket ticket) {

        Objects.requireNonNull(ticket, "Ticket is required");

        return new TicketDetailResponse(

                ticket.getId().value(),

                ticket.getRequesterId().value(),

                ticket.getCategoryId().value(),

                ticket.getSubject(),

                ticket.getDescription(),

                ticket.getPriority().name(),

                ticket.getStatus().name(),

                ticket.getCreatedAt(),

                ticket.getUpdatedAt()

        );

    }

}
