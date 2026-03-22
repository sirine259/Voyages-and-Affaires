package com.esprit.voyagesaffaires.user.controller;

import com.esprit.voyagesaffaires.user.dto.CreateEmployeeRequest;
import com.esprit.voyagesaffaires.user.dto.EmployeeDTO;
import com.esprit.voyagesaffaires.user.enums.EmployeeStatus;
import com.esprit.voyagesaffaires.user.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@Tag(name = "Employees", description = "Employee management endpoints")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    @Operation(summary = "Get all employees")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        EmployeeDTO employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @PostMapping
    @Operation(summary = "Create new employee")
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeDTO employee = employeeService.createEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    @GetMapping("/entreprise/{entrepriseId}")
    @Operation(summary = "Get employees by entreprise")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByEntreprise(@PathVariable Long entrepriseId) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByEntreprise(entrepriseId);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get employees by status")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByStatus(@PathVariable EmployeeStatus status) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByStatus(status);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/entreprise/{entrepriseId}/status/{status}")
    @Operation(summary = "Get employees by entreprise and status")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByEntrepriseAndStatus(
            @PathVariable Long entrepriseId, 
            @PathVariable EmployeeStatus status) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByEntrepriseAndStatus(entrepriseId, status);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/code/{employeeCode}")
    @Operation(summary = "Get employee by code")
    public ResponseEntity<EmployeeDTO> getEmployeeByCode(@PathVariable String employeeCode) {
        EmployeeDTO employee = employeeService.getEmployeeByCode(employeeCode);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/manager/{managerId}")
    @Operation(summary = "Get employees by manager")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByManager(@PathVariable Long managerId) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByManager(managerId);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/entreprise/{entrepriseId}/department/{department}")
    @Operation(summary = "Get employees by department")
    public ResponseEntity<List<EmployeeDTO>> getEmployeesByDepartment(
            @PathVariable Long entrepriseId, 
            @PathVariable String department) {
        List<EmployeeDTO> employees = employeeService.getEmployeesByDepartment(entrepriseId, department);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search")
    @Operation(summary = "Search employees by name")
    public ResponseEntity<List<EmployeeDTO>> searchEmployeesByName(@RequestParam String name) {
        List<EmployeeDTO> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(employees);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update employee")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employeeDTO) {
        EmployeeDTO updatedEmployee = employeeService.updateEmployee(id, employeeDTO);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
