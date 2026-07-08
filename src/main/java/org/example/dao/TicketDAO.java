package org.example.dao;

import org.example.entity.Ticket;
import org.example.enums.TicketCategory;
import org.example.enums.TicketStatus;

import java.util.List;
import java.util.Optional;

public interface TicketDAO extends GenericDAO<Ticket, Long> {
    Optional<Ticket> findByTicketNumber(String ticketNumber);
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByCategory(TicketCategory category);
    List<Ticket> search(String keyword);
}
