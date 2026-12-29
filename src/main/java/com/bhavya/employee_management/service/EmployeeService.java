package com.bhavya.employee_management.service;

import com.bhavya.employee_management.model.Employee;
import com.bhavya.employee_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    EmployeeRepository employeeRepository;

    EmployeeService(EmployeeRepository employeeRepository){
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

    public Employee update(int id, String field, String newValue) {
        Employee updated = employeeRepository.findById(id).orElse(null);

        if(updated!=null){
            if(field.equals("salary")){
                updated.setSalary(Integer.parseInt(newValue));
                return employeeRepository.save(updated);
            }
            else if(field.equals("email")){
                updated.setEmail(newValue);
                return employeeRepository.save(updated);
            }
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
