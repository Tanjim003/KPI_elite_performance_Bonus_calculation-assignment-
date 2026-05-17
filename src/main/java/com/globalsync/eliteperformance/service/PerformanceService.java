package com.globalsync.eliteperformance.service;

import com.globalsync.eliteperformance.dto.BonusResponseDto;
import com.globalsync.eliteperformance.dto.KpiRequestDto;
import com.globalsync.eliteperformance.entity.BonusRecord;
import com.globalsync.eliteperformance.entity.Employee;
import com.globalsync.eliteperformance.entity.PerformanceReview;
import com.globalsync.eliteperformance.exception.DuplicateReviewException;
import com.globalsync.eliteperformance.exception.EmployeeNotFoundException;
import com.globalsync.eliteperformance.repository.BonusRecordRepository;
import com.globalsync.eliteperformance.repository.EmployeeRepository;
import com.globalsync.eliteperformance.repository.PerformanceReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PerformanceService {

    private final EmployeeRepository          employeeRepo;
    private final PerformanceReviewRepository reviewRepo;
    private final BonusRecordRepository       bonusRepo;

    public PerformanceService(
            EmployeeRepository          employeeRepo,
            PerformanceReviewRepository reviewRepo,
            BonusRecordRepository       bonusRepo) {
        this.employeeRepo = employeeRepo;
        this.reviewRepo   = reviewRepo;
        this.bonusRepo    = bonusRepo;
    }


    @Transactional(rollbackFor = Exception.class)
    public BonusResponseDto calculateAndSave(KpiRequestDto req) {


        Employee employee = employeeRepo.findById(req.getEmployeeId())
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee not found with ID: " + req.getEmployeeId()));

        if (reviewRepo.existsByEmployeeIdAndYear(req.getEmployeeId(), req.getReviewYear())) {
            throw new DuplicateReviewException(
                    "A review for employee " + req.getEmployeeId() +
                    " already exists for year " + req.getReviewYear());
        }

        BigDecimal totalKpi = calculateTotalKpi(req);
        String category = determineCategory(totalKpi);
        BigDecimal bonusPct      = getBonusPercentage(category);
        BigDecimal bonusAmount   = calcBonusAmount(employee.getBaseSalary(), bonusPct);
        BigDecimal totalComp     = employee.getBaseSalary().add(bonusAmount);
        PerformanceReview review = buildReview(req, totalKpi);
        reviewRepo.save(review);

        BonusRecord bonusRecord = buildBonusRecord(req, totalKpi, category,
                                                   bonusPct, bonusAmount, totalComp);
        bonusRepo.save(bonusRecord);

        return buildResponse(employee, req, totalKpi, category,
                             bonusPct, bonusAmount, totalComp);
    }


    private BigDecimal calculateTotalKpi(KpiRequestDto req) {
        return BigDecimal.valueOf(req.getTaskCompletion())
                .add(BigDecimal.valueOf(req.getAttendance()))
                .add(BigDecimal.valueOf(req.getTeamCollaboration()))
                .add(BigDecimal.valueOf(req.getProblemSolving()))
                .add(BigDecimal.valueOf(req.getCommunication()))
                .add(BigDecimal.valueOf(req.getLeadership()))
                .add(BigDecimal.valueOf(req.getClientSatisfaction()))
                .setScale(2, RoundingMode.HALF_UP);
    }


    private String determineCategory(BigDecimal kpi) {
        double score = kpi.doubleValue();
        if (score >= 90) return "GOLD";
        if (score >= 75) return "SILVER";
        if (score >= 60) return "BRONZE";
        return "NONE";
    }

    private BigDecimal getBonusPercentage(String category) {
        return switch (category) {
            case "GOLD"   -> BigDecimal.valueOf(20);
            case "SILVER" -> BigDecimal.valueOf(12);
            case "BRONZE" -> BigDecimal.valueOf(5);
            default       -> BigDecimal.ZERO;
        };
    }


    private BigDecimal calcBonusAmount(BigDecimal baseSalary, BigDecimal pct) {
        return baseSalary
                .multiply(pct)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    private PerformanceReview buildReview(KpiRequestDto req, BigDecimal totalKpi) {
        PerformanceReview r = new PerformanceReview();
        r.setEmployeeId(req.getEmployeeId());
        r.setReviewYear(req.getReviewYear());
        r.setTaskCompletion(BigDecimal.valueOf(req.getTaskCompletion()));
        r.setAttendance(BigDecimal.valueOf(req.getAttendance()));
        r.setTeamCollaboration(BigDecimal.valueOf(req.getTeamCollaboration()));
        r.setProblemSolving(BigDecimal.valueOf(req.getProblemSolving()));
        r.setCommunication(BigDecimal.valueOf(req.getCommunication()));
        r.setLeadership(BigDecimal.valueOf(req.getLeadership()));
        r.setClientSatisfaction(BigDecimal.valueOf(req.getClientSatisfaction()));
        r.setTotalKpiScore(totalKpi);
        return r;
    }

    private BonusRecord buildBonusRecord(KpiRequestDto req, BigDecimal totalKpi,
                                          String category, BigDecimal bonusPct,
                                          BigDecimal bonusAmount, BigDecimal totalComp) {
        BonusRecord b = new BonusRecord();
        b.setEmployeeId(req.getEmployeeId());
        b.setReviewYear(req.getReviewYear());
        b.setTotalKpiScore(totalKpi);
        b.setCategory(category);
        b.setBonusPercentage(bonusPct);
        b.setBonusAmount(bonusAmount);
        b.setTotalCompensation(totalComp);
        return b;
    }

    private BonusResponseDto buildResponse(
            Employee emp, KpiRequestDto req, BigDecimal totalKpi,
            String category, BigDecimal bonusPct,
            BigDecimal bonusAmount, BigDecimal totalComp) {

        BonusResponseDto dto = new BonusResponseDto();
        dto.setEmployeeId(emp.getEmployeeId());
        dto.setEmployeeName(emp.getName());
        dto.setDesignation(emp.getDesignation());
        dto.setReviewYear(req.getReviewYear());

        dto.setTaskCompletion(BigDecimal.valueOf(req.getTaskCompletion()));
        dto.setAttendance(BigDecimal.valueOf(req.getAttendance()));
        dto.setTeamCollaboration(BigDecimal.valueOf(req.getTeamCollaboration()));
        dto.setProblemSolving(BigDecimal.valueOf(req.getProblemSolving()));
        dto.setCommunication(BigDecimal.valueOf(req.getCommunication()));
        dto.setLeadership(BigDecimal.valueOf(req.getLeadership()));
        dto.setClientSatisfaction(BigDecimal.valueOf(req.getClientSatisfaction()));
        dto.setTotalKpiScore(totalKpi);

        dto.setCategory(category);
        dto.setBonusPercentage(bonusPct);
        dto.setBaseSalary(emp.getBaseSalary());
        dto.setBonusAmount(bonusAmount);
        dto.setTotalCompensation(totalComp);
        dto.setMessage("Performance review and bonus calculated successfully.");
        return dto;
    }
}
