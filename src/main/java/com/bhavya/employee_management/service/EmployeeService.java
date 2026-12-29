package com.bhavya.employee_management.service;

import com.bhavya.employee_management.model.Employee;
import com.bhavya.employee_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getEmpList() {
        return employeeRepository.findAll();
    }

    public Employee createEmp(Employee emp) {
        return employeeRepository.save(emp);
    }

    public Employee getEmp(int id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee update(int id, Employee emp) {
        Employee updated = employeeRepository.findById(id).orElse(null);

        if(updated!=null) {
            updated.setName(emp.getName());
            updated.setEmail(emp.getEmail());
            updated.setSalary(emp.getSalary());
            return employeeRepository.save(updated);
        }
        return null;
    }

    public boolean deleteEmp(int id) {
        boolean exists = employeeRepository.existsById(id);
        if(exists){
            employeeRepository.deleteById(id);
            return true;
        }
        else{
            return false;
        }
    }
}
