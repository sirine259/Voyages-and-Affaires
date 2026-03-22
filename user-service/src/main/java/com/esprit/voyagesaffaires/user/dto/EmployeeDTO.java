package com.esprit.voyagesaffaires.user.dto;

import com.esprit.voyagesaffaires.user.enums.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private Long entrepriseId;
    private String position;
    private String department;
    private LocalDate hireDate;
    private Double salary;
    private String skills;
    private EmployeeStatus status;
    private Long managerId;
    private String employeeCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
