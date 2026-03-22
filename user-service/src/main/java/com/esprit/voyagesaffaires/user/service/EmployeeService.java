package com.esprit.voyagesaffaires.user.service;

import com.esprit.voyagesaffaires.user.dto.CreateEmployeeRequest;
import com.esprit.voyagesaffaires.user.dto.EmployeeDTO;
import com.esprit.voyagesaffaires.user.enums.EmployeeStatus;
import com.esprit.voyagesaffaires.user.mapper.EmployeeMapper;
import com.esprit.voyagesaffaires.user.model.Employee;
import com.esprit.voyagesaffaires.user.model.User;
import com.esprit.voyagesaffaires.user.repository.EmployeeRepository;
import com.esprit.voyagesaffaires.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final EmployeeMapper employeeMapper;

    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return employeeMapper.toDTO(employee);
    }

    public EmployeeDTO createEmployee(CreateEmployeeRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        if (employeeRepository.findByEmployeeCode(request.getEmployeeCode()).isPresent()) {
            throw new RuntimeException("Employee code already exists: " + request.getEmployeeCode());
        }

        Employee employee = new Employee();
        employee.setUser(user);
        employee.setEntrepriseId(request.getEntrepriseId());
        employee.setPosition(request.getPosition());
        employee.setDepartment(request.getDepartment());
        employee.setHireDate(request.getHireDate());
        employee.setSalary(request.getSalary());
        employee.setSkills(request.getSkills());
        employee.setStatus(request.getStatus());
        employee.setManagerId(request.getManagerId());
        employee.setEmployeeCode(request.getEmployeeCode());

        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

    public List<EmployeeDTO> getEmployeesByEntreprise(Long entrepriseId) {
        return employeeRepository.findByEntrepriseId(entrepriseId).stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> getEmployeesByStatus(EmployeeStatus status) {
        return employeeRepository.findByStatus(status).stream()
                .map((Object employee) -> employeeMapper.toDTO((Employee) employee))
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> getEmployeesByEntrepriseAndStatus(Long entrepriseId, EmployeeStatus status) {
        return employeeRepository.findByEntrepriseIdAndStatus(entrepriseId, status).stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO getEmployeeByCode(String employeeCode) {
        Employee employee = employeeRepository.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("Employee not found with code: " + employeeCode));
        return employeeMapper.toDTO(employee);
    }

    public List<EmployeeDTO> getEmployeesByManager(Long managerId) {
        return employeeRepository.findByManagerId(managerId).stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> getEmployeesByDepartment(Long entrepriseId, String department) {
        return employeeRepository.findByEntrepriseIdAndDepartment(entrepriseId, department).stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> searchEmployeesByName(String name) {
        return employeeRepository.findByNameContaining(name).stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employee.setPosition(employeeDTO.getPosition());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setSalary(employeeDTO.getSalary());
        employee.setSkills(employeeDTO.getSkills());
        employee.setStatus(employeeDTO.getStatus());
        employee.setManagerId(employeeDTO.getManagerId());

        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }
}
