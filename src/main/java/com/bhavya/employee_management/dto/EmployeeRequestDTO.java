package com.bhavya.employee_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class EmployeeRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @Positive(message = "Salary must be positive")
    private int salary;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Department is required")
    private String department;
}
