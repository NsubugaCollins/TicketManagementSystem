package org.example.handler;

import org.example.exception.TicketAlreadyClosedException;
import org.example.exception.TicketNotFoundException;
import org.example.exception.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    public static void handle(Exception e){
        //Validation error
        if(e instanceof ValidationException){
            System.out.println("Validation error: " + e.getMessage());
            logger.warn("Validation failed: {}", e.getMessage());
            return;
        }

        //Not found
        if(e instanceof TicketNotFoundException){
            System.out.println("Not found: " +e.getMessage());
            logger.warn("Not found: {}", e.getMessage());
            return;
        }

        //Business rule
        if(e instanceof TicketAlreadyClosedException){
            System.out.println("Ticket already closed: " + e.getMessage());
            logger.warn("Ticket already closed: {}", e.getMessage());
        }

        //Generic error
        System.out.println("Unexpected Error occurred");
        logger.warn("Unexpected error", e);

    }
}
