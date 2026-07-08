package org.example.service;

import org.example.dto.TicketRequestDTO;
import org.example.dto.TicketResponseDTO;
import org.example.entity.Ticket;
import org.example.enums.TicketCategory;
import org.example.enums.TicketStatus;

import java.util.List;

public interface TicketService {
    TicketResponseDTO createTicket(TicketRequestDTO requestDTO);

    TicketResponseDTO updateTicket(Long id, TicketRequestDTO requestDTO);

    void deleteTicket(Long id);

    TicketResponseDTO getTicketById(Long id);

    TicketResponseDTO getByTicketNumber(String ticketNumber);

    List<TicketResponseDTO> getAllTickets();

    List<TicketResponseDTO> searchTickets(String keyword);

    List<TicketResponseDTO> getByStatus(TicketStatus status);

    List<TicketResponseDTO> getByCategory(TicketCategory category);
}
