package com.esprit.voyagesaffaires.user.mapper;

import com.esprit.voyagesaffaires.user.dto.EmployeeDTO;
import com.esprit.voyagesaffaires.user.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }

        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setEntrepriseId(employee.getEntrepriseId());
        dto.setPosition(employee.getPosition());
        dto.setDepartment(employee.getDepartment());
        dto.setHireDate(employee.getHireDate());
        dto.setSalary(employee.getSalary());
        dto.setSkills(employee.getSkills());
        dto.setStatus(employee.getStatus());
        dto.setManagerId(employee.getManagerId());
        dto.setEmployeeCode(employee.getEmployeeCode());
        dto.setCreatedAt(employee.getCreatedAt());
        dto.setUpdatedAt(employee.getUpdatedAt());

        if (employee.getUser() != null) {
            dto.setUsername(employee.getUser().getUsername());
            dto.setEmail(employee.getUser().getEmail());
            dto.setFirstName(employee.getUser().getFirstName());
            dto.setLastName(employee.getUser().getLastName());
            dto.setPhoneNumber(employee.getUser().getPhoneNumber());
        }

        return dto;
    }
}
