package com.globalsync.eliteperformance.controller;

import com.globalsync.eliteperformance.dto.ApiResponse;
import com.globalsync.eliteperformance.entity.BonusRecord;
import com.globalsync.eliteperformance.entity.Employee;
import com.globalsync.eliteperformance.repository.EmployeeRepository;
import com.globalsync.eliteperformance.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bonuses")
public class BonusController {

    private final EmployeeService    employeeService;
    private final EmployeeRepository employeeRepository;

    public BonusController(EmployeeService employeeService,
                           EmployeeRepository employeeRepository) {
        this.employeeService    = employeeService;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<BonusRecord>>> getAllBonuses() {
        List<BonusRecord> records = employeeService.getAllBonusRecords();
        return ResponseEntity.ok(ApiResponse.ok("All bonus records retrieved.", records));
    }

    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<List<BonusRecord>>> getMyBonuses(
            @AuthenticationPrincipal UserDetails userDetails) {

        Employee employee = employeeRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));

        List<BonusRecord> records = employeeService.getMyBonusRecords(employee.getEmployeeId());
        return ResponseEntity.ok(ApiResponse.ok("Your bonus records retrieved.", records));
    }

    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<List<BonusRecord>>> getBonusesForEmployee(
            @PathVariable Long employeeId) {

        List<BonusRecord> records = employeeService.getBonusRecordsForEmployee(employeeId);
        return ResponseEntity.ok(
                ApiResponse.ok("Bonus records for employee " + employeeId + " retrieved.", records));
    }
}
