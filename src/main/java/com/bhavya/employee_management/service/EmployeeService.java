package com.bhavya.employee_management.service;

import com.bhavya.employee_management.dto.EmployeeRequestDTO;
import com.bhavya.employee_management.dto.EmployeeResponseDTO;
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

    public Page<EmployeeResponseDTO> getEmpList(int page, int size, String name, String department, String sortBy, String sortDir) {
        Set<String> allowed_sorting = Set.of("id","name","salary","department");

        if(!allowed_sorting.contains(sortBy)) throw new IllegalArgumentException(sortBy);

        Sort sort = ("desc".equalsIgnoreCase(sortDir)) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        boolean hasName = name!=null && !name.isBlank();
        boolean hasDept = department!=null && !department.isBlank();
        Page<Employee> result;
        if(hasName && hasDept){
            result = employeeRepository.findByNameContainingIgnoreCaseAndDepartmentIgnoreCase(name,department, pageable);
        }
        else if(hasName){
            result = employeeRepository.findByNameContainingIgnoreCase(name, pageable);
        }
        else if(hasDept){
            result = employeeRepository.findByDepartmentIgnoreCase(department, pageable);
        }
        else{
            result = employeeRepository.findAll(pageable);
        }
        return result.map(this::toResponseDto);
    }

    public EmployeeResponseDTO createEmp(EmployeeRequestDTO emp) {
        boolean emailExists = employeeRepository.existsByEmail(emp.getEmail());
        if(emailExists) throw new DataIntegrityViolationException(emp.getEmail());
        Employee saved = employeeRepository.save(toEntity(emp));
        return toResponseDto(saved);
    }

    public EmployeeResponseDTO getEmp(Integer id) {
        Employee get = employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFound(id));
        return toResponseDto(get);
    }

    public EmployeeResponseDTO updateEmp(Integer id, EmployeeRequestDTO emp) {
        Employee updated = employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFound(id));

        updated.setName(emp.getName());
        updated.setEmail(emp.getEmail());
        updated.setSalary(emp.getSalary());
        updated.setDepartment(emp.getDepartment());
        Employee saved = employeeRepository.save(updated);
        return toResponseDto(saved);
    }

    public void deleteEmp(Integer id) {
        boolean exists = employeeRepository.existsById(id);
        if(exists){
            employeeRepository.deleteById(id);
            return;
        }
        throw new EmployeeNotFound(id);
    }

    public Employee toEntity(EmployeeRequestDTO reqDto){
        return new Employee(null, reqDto.getName(), reqDto.getSalary(), reqDto.getEmail(), reqDto.getDepartment());
    }

    public EmployeeResponseDTO toResponseDto(Employee emp){
        return new EmployeeResponseDTO(emp.getId(), emp.getName(), emp.getSalary(), emp.getEmail(), emp.getDepartment());
    }
}
