package com.codewithsamboudouc.backendhelpdeskai.mapper;

import com.codewithsamboudouc.backendhelpdeskai.dto.TicketResponseDTO;
import com.codewithsamboudouc.backendhelpdeskai.entity.TicketEntity;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    public TicketResponseDTO mapToResponse(TicketEntity ticket) {
        return TicketResponseDTO.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .ticketStatus(ticket.getTicketStatus())
                .ticketPriority(ticket.getTicketPriority())
                .createdBy(ticket.getCreatedBy().getEmail())
                .assignedTo(
                        ticket.getAssignedTo() !=null
                        ? ticket.getAssignedTo().getEmail()
                                : null
                )
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
