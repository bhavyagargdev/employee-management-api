package com.bhavya.employee_management.controller;

import com.bhavya.employee_management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bhavya.employee_management.model.Employee;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<Page<Employee>> getEmpList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(required = false) String name, @RequestParam(required = false) String department, @RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir){
        return ResponseEntity.ok(employeeService.getEmpList(page,size,name,department, sortBy, sortDir));
    }

    @PostMapping
    public ResponseEntity<Employee> createEmp(@RequestBody @Valid Employee emp){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmp(emp));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmp(@PathVariable int id){
        return ResponseEntity.ok(employeeService.getEmp(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmp(@PathVariable int id, @RequestBody @Valid Employee emp){
        return ResponseEntity.ok(employeeService.updateEmp(id,emp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmp(@PathVariable int id){
        employeeService.deleteEmp(id);
        return ResponseEntity.noContent().build();
    }
}
