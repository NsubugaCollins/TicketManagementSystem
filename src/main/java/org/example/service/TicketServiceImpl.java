package org.example.service;

import org.example.dao.TicketDAO;
import org.example.dto.TicketRequestDTO;
import org.example.dto.TicketResponseDTO;
import org.example.entity.Ticket;
import org.example.enums.TicketCategory;
import org.example.enums.TicketStatus;
import org.example.exception.TicketAlreadyClosedException;
import org.example.exception.TicketNotFoundException;
import org.example.mapper.TicketMapper;
import org.example.validator.TicketValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;

public class TicketServiceImpl implements TicketService {

    private static final Logger logger =
            LoggerFactory.getLogger(TicketServiceImpl.class);

    private final TicketDAO ticketDAO;

    public TicketServiceImpl(TicketDAO ticketDAO) {
        this.ticketDAO = ticketDAO;
    }

    // CREATE
    @Override
    public  TicketResponseDTO createTicket(TicketRequestDTO requestDTO) {

        logger.info("Creating ticket for {}", requestDTO.getCustomerName());

        TicketValidator.validate(requestDTO);

        Ticket ticket = TicketMapper.toEntity(requestDTO);

        ticket.setTicketNumber(generateTicketNumber());

        Ticket saved = ticketDAO.save(ticket);

        logger.info("Ticket created: {}", saved.getTicketNumber());

        return TicketMapper.toDTO(saved);
    }

    // UPDATE
    @Override
    public TicketResponseDTO updateTicket(Long id, TicketRequestDTO requestDTO) {
        TicketValidator.validate(requestDTO);

        Ticket existing = ticketDAO.findById(id)
                .orElseThrow(() ->
                        new TicketNotFoundException("Ticket not found: " + id));

        if (existing.getStatus() == TicketStatus.CLOSED) {
            throw new TicketAlreadyClosedException("Cannot update CLOSED ticket");
        }

        // safer: reuse mapping logic partially
        Ticket updatedData = TicketMapper.toEntity(requestDTO);

        existing.setCustomerName(updatedData.getCustomerName());
        existing.setEmail(updatedData.getEmail());
        existing.setPhone(updatedData.getPhone());
        existing.setCategory(updatedData.getCategory());
        existing.setPriority(updatedData.getPriority());
        existing.setDescription(updatedData.getDescription());

        Ticket updated = ticketDAO.update(existing);

        return TicketMapper.toDTO(updated);
    }

    // DELETE
    @Override
    public void deleteTicket(Long id) {

        Ticket ticket = ticketDAO.findById(id)
                .orElseThrow(() ->
                        new TicketNotFoundException("Ticket not found: " + id));

        if (ticket.getStatus() == TicketStatus.OPEN ||
                ticket.getStatus() == TicketStatus.IN_PROGRESS) {

            throw new IllegalStateException("Cannot delete active ticket");
        }

        ticketDAO.delete(id);
    }


    // GET BY ID
    @Override
    public TicketResponseDTO getTicketById(Long id) {

        Ticket ticket = ticketDAO.findById(id)
                .orElseThrow(() ->
                        new TicketNotFoundException("Ticket not found: " + id));

        return TicketMapper.toDTO(ticket);
    }

    // GET BY NUMBER
    @Override
    public TicketResponseDTO getByTicketNumber(String ticketNumber) {

        Ticket ticket = ticketDAO.findByTicketNumber(ticketNumber)
                .orElseThrow(() ->
                        new TicketNotFoundException("Ticket not found"));

        return TicketMapper.toDTO(ticket);
    }

    // GET ALL
    @Override
    public List<TicketResponseDTO> getAllTickets() {

        return ticketDAO.findAll()
                .stream()
                .map(TicketMapper::toDTO)
                .toList();
    }

    // SEARCH
    @Override
    public List<TicketResponseDTO> searchTickets(String keyword) {

        return ticketDAO.search(keyword)
                .stream()
                .map(TicketMapper::toDTO)
                .toList();
    }

    // STATUS
    @Override
    public List<TicketResponseDTO> getByStatus(TicketStatus status) {

        return ticketDAO.findByStatus(status)
                .stream()
                .map(TicketMapper::toDTO)
                .toList();
    }

    // CATEGORY
    @Override
    public List<TicketResponseDTO> getByCategory(TicketCategory category) {

        return ticketDAO.findByCategory(category)
                .stream()
                .map(TicketMapper::toDTO)
                .toList();
    }

    // TICKET NUMBER GENERATOR
    private String generateTicketNumber() {

        String date = java.time.LocalDate.now()
                .toString()
                .replace("-", "");

        String random = UUID.randomUUID()
                .toString()
                .substring(0, 5)
                .toUpperCase();

        return "TKT-" + date + "-" + random;
    }
}