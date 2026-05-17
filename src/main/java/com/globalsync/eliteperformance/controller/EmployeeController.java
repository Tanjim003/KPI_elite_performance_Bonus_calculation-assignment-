package com.globalsync.eliteperformance.controller;

import com.globalsync.eliteperformance.dto.ApiResponse;
import com.globalsync.eliteperformance.entity.Employee;
import com.globalsync.eliteperformance.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<List<Employee>>> getAll() {
        List<Employee> employees = employeeService.getAllEmployees();
        employees.forEach(e -> e.setPassword("[PROTECTED]"));
        return ResponseEntity.ok(ApiResponse.ok("Employees retrieved.", employees));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<Employee>> getOne(@PathVariable Long id) {
        Employee employee = employeeService.getEmployee(id);
        employee.setPassword("[PROTECTED]");
        return ResponseEntity.ok(ApiResponse.ok("Employee retrieved.", employee));
    }
}
