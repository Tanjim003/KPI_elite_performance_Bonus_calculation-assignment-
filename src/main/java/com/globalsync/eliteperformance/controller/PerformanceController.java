package com.globalsync.eliteperformance.controller;

import com.globalsync.eliteperformance.dto.ApiResponse;
import com.globalsync.eliteperformance.dto.BonusResponseDto;
import com.globalsync.eliteperformance.dto.KpiRequestDto;
import com.globalsync.eliteperformance.service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performances")
public class PerformanceController {

    private final PerformanceService performanceService;

    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }


    @PostMapping("/calculate")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<ApiResponse<BonusResponseDto>> calculateBonus(
            @Valid @RequestBody KpiRequestDto request) {

        BonusResponseDto result = performanceService.calculateAndSave(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Bonus calculated and saved successfully.", result));
    }
}
