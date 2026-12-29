package com.bhavya.employee_management.controller;

import com.bhavya.employee_management.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bhavya.employee_management.model.Employee;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmpList(){
        return ResponseEntity.ok(employeeService.getEmpList());
    }

    @PostMapping
    public ResponseEntity<Employee> createEmp(@RequestBody Employee emp){
        Employee created = employeeService.createEmp(emp);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmp(@PathVariable int id){
        Employee get = employeeService.getEmp(id);
        if(get!=null){
            return ResponseEntity.ok(get);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable int id, @RequestParam String field, @RequestParam String newValue){
        Employee updated = employeeService.update(id,field,newValue);
        if(updated!=null){
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmp(@PathVariable int id){
        boolean isDeleted = employeeService.deleteEmp(id);
        return isDeleted ? ResponseEntity.ok("Deletion successful") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee with given id do not exist.");
    }
}
