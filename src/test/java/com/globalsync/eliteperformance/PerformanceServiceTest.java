package com.globalsync.eliteperformance;

import com.globalsync.eliteperformance.dto.BonusResponseDto;
import com.globalsync.eliteperformance.dto.KpiRequestDto;
import com.globalsync.eliteperformance.entity.BonusRecord;
import com.globalsync.eliteperformance.entity.Employee;
import com.globalsync.eliteperformance.entity.PerformanceReview;
import com.globalsync.eliteperformance.repository.BonusRecordRepository;
import com.globalsync.eliteperformance.repository.EmployeeRepository;
import com.globalsync.eliteperformance.repository.PerformanceReviewRepository;
import com.globalsync.eliteperformance.service.PerformanceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PerformanceServiceTest {

    @Mock private EmployeeRepository          employeeRepo;
    @Mock private PerformanceReviewRepository reviewRepo;
    @Mock private BonusRecordRepository       bonusRepo;

    @InjectMocks
    private PerformanceService service;

    private Employee sampleEmployee;

    @BeforeEach
    void setUp() {
        sampleEmployee = new Employee();
        sampleEmployee.setEmployeeId(1L);
        sampleEmployee.setName("Carol Hossain");
        sampleEmployee.setDesignation("Software Engineer");
        sampleEmployee.setBaseSalary(new BigDecimal("50000.00"));
        sampleEmployee.setRole("EMPLOYEE");
    }

    // ── Helper to create a KPI request ────────────────────────────
    private KpiRequestDto buildRequest(
            Long empId, int year,
            double tc, double at, double tcb,
            double ps, double com, double ld, double cs) {
        KpiRequestDto req = new KpiRequestDto();
        req.setEmployeeId(empId);
        req.setReviewYear(year);
        req.setTaskCompletion(tc);
        req.setAttendance(at);
        req.setTeamCollaboration(tcb);
        req.setProblemSolving(ps);
        req.setCommunication(com);
        req.setLeadership(ld);
        req.setClientSatisfaction(cs);
        return req;
    }

    // ── Test: Gold Tier (score = 92, as per assignment example) ───
    @Test
    @DisplayName("Gold Tier: KPI 92 → 20% bonus → total 60000")
    void goldTierExample() {
        // Assignment example: TC=25, AT=15, TCB=15, PS=15, COM=8, LD=7, CS=7 = 92
        KpiRequestDto req = buildRequest(1L, 2025, 25, 15, 15, 15, 8, 7, 7);

        when(employeeRepo.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        when(reviewRepo.existsByEmployeeIdAndYear(1L, 2025)).thenReturn(false);
        when(reviewRepo.save(any(PerformanceReview.class))).thenAnswer(i -> i.getArgument(0));
        when(bonusRepo.save(any(BonusRecord.class))).thenAnswer(i -> i.getArgument(0));

        BonusResponseDto result = service.calculateAndSave(req);

        assertEquals(new BigDecimal("92.00"), result.getTotalKpiScore());
        assertEquals("GOLD", result.getCategory());
        assertEquals(new BigDecimal("20"), result.getBonusPercentage());
        assertEquals(new BigDecimal("10000.00"), result.getBonusAmount());
        assertEquals(new BigDecimal("60000.00"), result.getTotalCompensation());
    }

    // ── Test: Silver Tier ──────────────────────────────────────────
    @Test
    @DisplayName("Silver Tier: KPI 80 → 12% bonus")
    void silverTier() {
        // TC=20, AT=14, TCB=13, PS=12, COM=8, LD=7, CS=6 = 80
        KpiRequestDto req = buildRequest(1L, 2025, 20, 14, 13, 12, 8, 7, 6);

        when(employeeRepo.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        when(reviewRepo.existsByEmployeeIdAndYear(1L, 2025)).thenReturn(false);
        when(reviewRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        when(bonusRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        BonusResponseDto result = service.calculateAndSave(req);

        assertEquals(new BigDecimal("80.00"), result.getTotalKpiScore());
        assertEquals("SILVER", result.getCategory());
        assertEquals(new BigDecimal("12"), result.getBonusPercentage());
        assertEquals(new BigDecimal("6000.00"), result.getBonusAmount());
    }

    // ── Test: Bronze Tier ─────────────────────────────────────────
    @Test
    @DisplayName("Bronze Tier: KPI 65 → 5% bonus")
    void bronzeTier() {
        // TC=15, AT=12, TCB=12, PS=10, COM=7, LD=5, CS=4 = 65
        KpiRequestDto req = buildRequest(1L, 2025, 15, 12, 12, 10, 7, 5, 4);

        when(employeeRepo.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        when(reviewRepo.existsByEmployeeIdAndYear(1L, 2025)).thenReturn(false);
        when(reviewRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        when(bonusRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        BonusResponseDto result = service.calculateAndSave(req);

        assertEquals("BRONZE", result.getCategory());
        assertEquals(new BigDecimal("5"), result.getBonusPercentage());
        assertEquals(new BigDecimal("2500.00"), result.getBonusAmount());
    }

    // ── Test: No Tier ─────────────────────────────────────────────
    @Test
    @DisplayName("No Tier: KPI < 60 → 0% bonus")
    void noTier() {
        // TC=10, AT=8, TCB=8, PS=8, COM=5, LD=5, CS=5 = 49
        KpiRequestDto req = buildRequest(1L, 2025, 10, 8, 8, 8, 5, 5, 5);

        when(employeeRepo.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        when(reviewRepo.existsByEmployeeIdAndYear(1L, 2025)).thenReturn(false);
        when(reviewRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        when(bonusRepo.save(any())).thenAnswer(i -> i.getArgument(0));

        BonusResponseDto result = service.calculateAndSave(req);

        assertEquals("NONE", result.getCategory());
        assertEquals(BigDecimal.ZERO, result.getBonusPercentage());
        assertEquals(new BigDecimal("0.00"), result.getBonusAmount());
        assertEquals(new BigDecimal("50000.00"), result.getTotalCompensation());
    }
}
