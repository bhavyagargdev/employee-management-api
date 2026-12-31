package com.bhavya.employee_management.service;

import com.bhavya.employee_management.exception.EmployeeNotFound;
import com.bhavya.employee_management.model.Employee;
import com.bhavya.employee_management.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public Page<Employee> getEmpList(int page, int size, String name, String department, String sortBy, String sortDir) {
        Set<String> allowed_sorting = Set.of("id","name","salary","department");

        if(!allowed_sorting.contains(sortBy)) throw new IllegalArgumentException(sortBy);

        Sort sort = ("desc".equalsIgnoreCase(sortDir)) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        boolean hasName = name!=null && !name.isBlank();
        boolean hasDept = department!=null && !department.isBlank();
        if(hasName && hasDept){
            return employeeRepository.findByNameContainingIgnoreCaseAndDepartmentIgnoreCase(name,department, pageable);
        }
        if(hasName){
            return employeeRepository.findByNameContainingIgnoreCase(name, pageable);
        }
        if(hasDept){
            return employeeRepository.findByDepartmentIgnoreCase(department, pageable);
        }
        return employeeRepository.findAll(pageable);
    }

    public Employee createEmp(Employee emp) {
        boolean emailExists = employeeRepository.existsByEmail(emp.getEmail());
        if(emailExists) throw new DataIntegrityViolationException(emp.getEmail());
        return employeeRepository.save(emp);
    }

    public Employee getEmp(int id) {
        return employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFound(id));
    }

    public Employee updateEmp(int id, Employee emp) {
        Employee updated = employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFound(id));

        updated.setName(emp.getName());
        updated.setEmail(emp.getEmail());
        updated.setSalary(emp.getSalary());
        updated.setDepartment(emp.getDepartment());
        return employeeRepository.save(updated);
    }

    public void deleteEmp(int id) {
        boolean exists = employeeRepository.existsById(id);
        if(exists){
            employeeRepository.deleteById(id);
            return;
        }
        throw new EmployeeNotFound(id);
    }
}
