package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.enums.TicketCategory;
import org.example.enums.TicketPriority;
import org.example.enums.TicketStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponseDTO {

    private Long id;

    private String ticketNumber;

    private String customerName;

    private String email;

    private String phone;

    private TicketCategory category;

    private TicketPriority priority;

    private TicketStatus status;

    private String description;

    private String comments;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;



    // Getters and Setters
}