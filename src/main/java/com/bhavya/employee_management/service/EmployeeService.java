package com.bhavya.employee_management.service;

import com.bhavya.employee_management.exception.EmployeeNotFound;
import com.bhavya.employee_management.model.Employee;
import com.bhavya.employee_management.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public List<Employee> getEmpList(String name, String department) {
        boolean hasName = name!=null && !name.isBlank();
        boolean hasDept = department!=null && !department.isBlank();
        if(hasName && hasDept){
            return employeeRepository.findByNameContainingIgnoreCaseAndDepartmentIgnoreCase(name,department);
        }
        if(hasName){
            return employeeRepository.findByNameContainingIgnoreCase(name);
        }
        if(hasDept){
            return employeeRepository.findByDepartmentIgnoreCase(department);
        }
        return employeeRepository.findAll();
    }

    public Employee createEmp(Employee emp) {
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
