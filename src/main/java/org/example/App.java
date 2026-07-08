package org.example;

import org.example.controller.TicketController;

public class App {
    public static void main(String[] args) {
        org.example.dao.TicketDAO ticketDAO = new org.example.dao.TicketDAOImpl();
        org.example.service.TicketService ticketService = new org.example.service.TicketServiceImpl(ticketDAO);
        TicketController controller = new TicketController(ticketService);
        controller.start();
    }
}
