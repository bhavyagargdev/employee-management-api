package com.bhavya.employee_management.controller;

import com.bhavya.employee_management.dto.EmployeeRequestDTO;
import com.bhavya.employee_management.dto.EmployeeResponseDTO;
import com.bhavya.employee_management.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDTO>> getEmpList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size, @RequestParam(required = false) String name, @RequestParam(required = false) String department, @RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String sortDir){
        return ResponseEntity.ok(employeeService.getEmpList(page,size,name,department, sortBy, sortDir));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmp(@RequestBody @Valid EmployeeRequestDTO emp){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmp(emp));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmp(@PathVariable Integer id){
        return ResponseEntity.ok(employeeService.getEmp(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmp(@PathVariable Integer id, @RequestBody @Valid EmployeeRequestDTO emp){
        return ResponseEntity.ok(employeeService.updateEmp(id,emp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmp(@PathVariable Integer id){
        employeeService.deleteEmp(id);
        return ResponseEntity.noContent().build();
    }
}
