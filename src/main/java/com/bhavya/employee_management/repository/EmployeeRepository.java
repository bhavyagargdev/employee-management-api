package com.bhavya.employee_management.repository;

import com.bhavya.employee_management.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

    Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);
    Page<Employee> findByNameContainingIgnoreCaseAndDepartmentIgnoreCase(String name, String department, Pageable pageable);
}
