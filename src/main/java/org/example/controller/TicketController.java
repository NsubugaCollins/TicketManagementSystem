package org.example.controller;

import org.example.dto.TicketRequestDTO;
import org.example.dto.TicketResponseDTO;
import org.example.enums.TicketCategory;
import org.example.enums.TicketPriority;
import org.example.enums.TicketStatus;
import org.example.exception.ValidationException;
import org.example.handler.GlobalExceptionHandler;
import org.example.service.TicketService;

import java.util.List;
import java.util.Scanner;

public class TicketController {
    private final TicketService ticketService;
    private final Scanner scanner = new Scanner(System.in);

    // Constructor Injection
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public void start() {

        while (true) {
            try {

                System.out.println("\n===== VIRTUAL SOLUTIONS CALL CENTER =====");
                System.out.println("1. Create Ticket");
                System.out.println("2. View All Tickets");
                System.out.println("3. Update Ticket");
                System.out.println("4. Delete Ticket");
                System.out.println("5. Search Tickets");
                System.out.println("6. View By Status");
                System.out.println("7. View By Category");
                System.out.println("0. Exit");

                System.out.print("Choose option: ");
                int option = Integer.parseInt(scanner.nextLine());

                switch (option) {

                    case 1 -> createTicket();
                    case 2 -> viewAll();
                    case 3 -> updateTicket();
                    case 4 -> deleteTicket();
                    case 5 -> search();
                    case 6 -> byStatus();
                    case 7 -> byCategory();
                    case 0 -> {
                        System.out.println("Exiting system...");
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }
            }catch (Exception e){
                GlobalExceptionHandler.handle(e);
            }
        }
    }

    // ================= CREATE =================
    private void createTicket() {
        try {

            TicketRequestDTO dto = new TicketRequestDTO();

            System.out.print("Customer Name: ");
            dto.setCustomerName(scanner.nextLine());

            System.out.print("Email: ");
            dto.setEmail(scanner.nextLine());

            System.out.print("Phone: ");
            dto.setPhone(scanner.nextLine());

            System.out.println("Category (SOFTWARE, HARDWARE, NETWORK, ACCOUNT, BILLING, OTHER): ");
            dto.setCategory(TicketCategory.valueOf(scanner.nextLine().toUpperCase()));
            
            System.out.println("Priority (LOW, MEDIUM, HIGH, URGENT): ");
            dto.setPriority(TicketPriority.valueOf(scanner.nextLine().toUpperCase()));

            System.out.print("Description: ");
            dto.setDescription(scanner.nextLine());

            TicketResponseDTO response = ticketService.createTicket(dto);

            System.out.println("\n Ticket Created Successfully!");
            System.out.println("Ticket Number: " + response.getTicketNumber());

        }catch (Exception e){
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= VIEW ALL =================
    private void viewAll() {
        try {

            List<TicketResponseDTO> tickets = ticketService.getAllTickets();

            System.out.println("\n===== ALL TICKETS =====");

            tickets.forEach(this::display);
        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= UPDATE =================
    private void updateTicket() {
        try {

            System.out.print("Enter Ticket ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            TicketRequestDTO dto = new TicketRequestDTO();

            System.out.print("New Customer Name: ");
            dto.setCustomerName(scanner.nextLine());

            System.out.print("New Email: ");
            dto.setEmail(scanner.nextLine());

            System.out.print("New Phone: ");
            dto.setPhone(scanner.nextLine());

            System.out.println("New Category: ");
            dto.setCategory(TicketCategory.valueOf(scanner.nextLine().toUpperCase()));

            System.out.println("New Priority: ");
            dto.setPriority(TicketPriority.valueOf(scanner.nextLine().toUpperCase()));

            System.out.print("New Description: ");
            dto.setDescription(scanner.nextLine());

            TicketResponseDTO updated = ticketService.updateTicket(id, dto);

            System.out.println("Ticket Updated Successfully!");
            System.out.println("Ticket Number: " + updated.getTicketNumber());

        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= DELETE =================
    private void deleteTicket() {
        try {

            System.out.print("Enter Ticket ID: ");
            Long id = Long.parseLong(scanner.nextLine());

            ticketService.deleteTicket(id);

            System.out.println("Ticket deleted successfully!");

        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= SEARCH =================
    private void search() {
        try {

            System.out.print("Enter keyword: ");
            String keyword = scanner.nextLine();

            List<TicketResponseDTO> results = ticketService.searchTickets(keyword);

            results.forEach(this::display);

        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= STATUS =================
    private void byStatus() {
        try {

            System.out.print("Enter status: ");
            TicketStatus status = TicketStatus.valueOf(scanner.nextLine().toUpperCase());

            List<TicketResponseDTO> list = ticketService.getByStatus(status);

            list.forEach(this::display);

        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= CATEGORY =================
    private void byCategory() {
        try {

            System.out.print("Enter category: ");
            TicketCategory category = TicketCategory.valueOf(scanner.nextLine().toUpperCase());

            List<TicketResponseDTO> list = ticketService.getByCategory(category);

            list.forEach(this::display);
        } catch (Exception e) {
            GlobalExceptionHandler.handle(e);
        }
    }

    // ================= DISPLAY =================
    private void display(TicketResponseDTO t) {

        System.out.println("\n---------------------------");
        System.out.println("ID: " + t.getId());
        System.out.println("Ticket No: " + t.getTicketNumber());
        System.out.println("Customer: " + t.getCustomerName());
        System.out.println("Email: " + t.getEmail());
        System.out.println("Phone: " + t.getPhone());
        System.out.println("Category: " + t.getCategory());
        System.out.println("Priority: " + t.getPriority());
        System.out.println("Status: " + t.getStatus());
        System.out.println("Description: " + t.getDescription());
        System.out.println("Comments: " + t.getComments());
        System.out.println("Created: " + t.getCreatedAt());
        System.out.println("---------------------------");
    }
}
