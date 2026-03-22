package com.esprit.voyagesaffaires.user.dto;

import com.esprit.voyagesaffaires.user.enums.EmployeeStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmployeeRequest {
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Entreprise ID is required")
    private Long entrepriseId;
    
    @NotBlank(message = "Position is required")
    private String position;
    
    private String department;
    
    @NotNull(message = "Hire date is required")
    private LocalDate hireDate;
    
    @Positive(message = "Salary must be positive")
    private Double salary;
    
    private String skills;
    
    private EmployeeStatus status = EmployeeStatus.ACTIVE;
    
    private Long managerId;
    
    @NotBlank(message = "Employee code is required")
    private String employeeCode;
}
