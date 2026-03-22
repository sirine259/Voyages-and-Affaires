package com.esprit.voyagesaffaires.user.repository;

import com.esprit.voyagesaffaires.user.enums.EmployeeStatus;
import com.esprit.voyagesaffaires.user.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    
    List<Employee> findByEntrepriseId(Long entrepriseId);
    
    List<Employee> findByEntrepriseIdAndStatus(Long entrepriseId, EmployeeStatus status);
    
    Optional<Employee> findByEmployeeCode(String employeeCode);
    
    List<Employee> findByManagerId(Long managerId);
    
    @Query("SELECT e FROM Employee e WHERE e.entrepriseId = :entrepriseId AND e.department = :department")
    List<Employee> findByEntrepriseIdAndDepartment(@Param("entrepriseId") Long entrepriseId, @Param("department") String department);
    
    @Query("SELECT e FROM Employee e WHERE e.user.firstName LIKE %:name% OR e.user.lastName LIKE %:name%")
    List<Employee> findByNameContaining(@Param("name") String name);

    Collection<Object> findByStatus(EmployeeStatus status);
}
