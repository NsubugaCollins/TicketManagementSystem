package org.example.mapper;

import org.example.dto.TicketRequestDTO;
import org.example.dto.TicketResponseDTO;
import org.example.entity.Ticket;
import org.example.enums.TicketStatus;

public class TicketMapper {

    // DTO to entity
    public static Ticket toEntity(TicketRequestDTO dto) {

        if (dto == null) return null;

        Ticket ticket = new Ticket();

        ticket.setCustomerName(dto.getCustomerName());
        ticket.setEmail(dto.getEmail());
        ticket.setPhone(dto.getPhone());
        ticket.setCategory(dto.getCategory());
        ticket.setPriority(dto.getPriority());
        ticket.setDescription(dto.getDescription());

        // default business rule
        ticket.setStatus(TicketStatus.OPEN);

        return ticket;
    }

    // ENTITY to RESPONSE DTO
    public static TicketResponseDTO toDTO(Ticket ticket) {

        if (ticket == null) return null;

        TicketResponseDTO dto = new TicketResponseDTO();

        dto.setId(ticket.getId());
        dto.setTicketNumber(ticket.getTicketNumber());
        dto.setCustomerName(ticket.getCustomerName());
        dto.setEmail(ticket.getEmail());
        dto.setPhone(ticket.getPhone());
        dto.setCategory(ticket.getCategory());
        dto.setPriority(ticket.getPriority());
        dto.setStatus(ticket.getStatus());
        dto.setDescription(ticket.getDescription());
        dto.setComments(ticket.getComments());
        dto.setCreatedAt(ticket.getCreatedAt());
        dto.setUpdatedAt(ticket.getUpdatedAt());

        return dto;
    }
}