package org.example.validator;

import org.example.dto.TicketRequestDTO;
import org.example.exception.ValidationException;

import java.util.regex.Pattern;

public class TicketValidator {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    public static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10,15}$");

    public static void validate(TicketRequestDTO dto){
        if(dto == null){
            throw new ValidationException("Request cannot be null");
        }

        //customer name
        if(dto.getCustomerName() == null || dto.getCustomerName().trim().isEmpty()){
            throw new ValidationException("Customer name is required");
        }
        if(dto.getCustomerName().length()<3){
            throw new ValidationException("Customer name must be at least 3 characters ");
        }

        //Email
        if(dto.getEmail() == null || !EMAIL_PATTERN.matcher(dto.getEmail()).matches()){
            throw new ValidationException("Invalid email format");
        }

        //phone
        if(dto.getPhone() == null || !PHONE_PATTERN.matcher(dto.getPhone()).matches()){
            throw new ValidationException("Phone number must be 10-15 digits only");
        }

        //Category
        if(dto.getCategory() == null){
            throw new ValidationException("Category is required");
        }

        //Priority
        if(dto.getPhone() == null){
            throw new ValidationException("Priority is required");
        }

        //Description
        if(dto.getDescription() == null || dto.getDescription().trim().length()<10){
            throw new ValidationException("Description must be at leat 10 characters");
        }
    }
}
