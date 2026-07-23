package com.codewithsamboudouc.backendhelpdeskai.service;

import com.codewithsamboudouc.backendhelpdeskai.dto.CreateTicketRequestDTO;
import com.codewithsamboudouc.backendhelpdeskai.dto.TicketResponseDTO;
import com.codewithsamboudouc.backendhelpdeskai.entity.TicketEntity;
import com.codewithsamboudouc.backendhelpdeskai.entity.TicketPriority;
import com.codewithsamboudouc.backendhelpdeskai.entity.TicketStatus;
import com.codewithsamboudouc.backendhelpdeskai.entity.UserEntity;
import com.codewithsamboudouc.backendhelpdeskai.mapper.TicketMapper;
import com.codewithsamboudouc.backendhelpdeskai.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private  final TicketMapper ticketMapper;

    public TicketResponseDTO createTicket(CreateTicketRequestDTO requestDTO, UserEntity currentUser){
        TicketEntity ticket = new TicketEntity();

        ticket.setTitle(requestDTO.getTitle());
        ticket.setDescription(requestDTO.getDescription());

        ticket.setCreatedBy(currentUser);

        ticket.setTicketStatus(TicketStatus.OPEN);
        ticket.setTicketPriority(TicketPriority.MEDIUM);

        TicketEntity savedTicket = ticketRepository.save(ticket);

        return ticketMapper.mapToResponse(savedTicket);
    }
}
