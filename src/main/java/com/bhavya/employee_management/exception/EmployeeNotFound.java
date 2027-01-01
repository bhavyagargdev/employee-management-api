package com.bhavya.employee_management.exception;

import org.springframework.http.ResponseEntity;

public class EmployeeNotFound extends RuntimeException {

    public EmployeeNotFound(Integer id) {
        super("Employee not found with id : "+id);
    }
}
