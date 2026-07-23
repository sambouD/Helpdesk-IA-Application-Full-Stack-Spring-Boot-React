package com.codewithsamboudouc.backendhelpdeskai.dto;

import com.codewithsamboudouc.backendhelpdeskai.entity.TicketPriority;
import com.codewithsamboudouc.backendhelpdeskai.entity.TicketStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//Ticket DTO
@Builder
public class TicketResponseDTO {

    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private TicketStatus ticketStatus;
    private TicketPriority ticketPriority;

    private String createdBy;
    private String assignedTo;
}
