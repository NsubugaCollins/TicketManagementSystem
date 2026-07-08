package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.example.enums.TicketCategory;
import org.example.enums.TicketPriority;
import org.example.enums.TicketStatus;
import org.hibernate.annotations.EmbeddedColumnNaming;

import java.time.LocalDateTime;

@Data
@Entity
@Table(
        name = "tickets",
        indexes={
                @Index(name = "ind_ticket_number", columnList = "ticket_number"),
                @Index(name = "idx_customer_name", columnList = "customer_name"),
                @Index(name = "idx_status", columnList = "status"),
                @Index(name = "idx_category", columnList = "category")
        }
)
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "ticket_number",nullable=false, unique=true, length = 30)
    private String ticketNumber;

    @NotBlank
    @Column(name = "customer_name", nullable = false, length = 100)
    private String customerName;

    @Column(name = "email", nullable = false, unique = false,  length = 100)
    private String email;

    @Column(nullable = false, length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketCategory category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketPriority  priority;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(columnDefinition = "TEXT")
    private String comments;

    @Column(name = "created_at", nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Version
    private Integer version;

    public Ticket(){

    }

    //automatically setting dates using lifecycle callbacks
    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if(status == null){
            status = TicketStatus.OPEN;
        }
    }

    @PreUpdate
    public void preUpdate(){
        updatedAt = LocalDateTime.now();
    }
}
