package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.enums.TicketCategory;
import org.example.enums.TicketPriority;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketRequestDTO {

    @NotBlank(message = "customer name is required")
    @Size(min = 3, max = 100)
    private String CustomerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email format.")
    private String email;

    @NotBlank(message = "Phone number is required.")
    @Size(min = 10, max = 15)
    private String phone;

    @NotNull(message = "category is required")
    private TicketCategory category;

    @NotNull(message = "Priority is required.")
    private TicketPriority priority;

    @NotBlank(message = "Description is required")
    @Size(min = 15, max = 10000)
    private String description;
    
}
