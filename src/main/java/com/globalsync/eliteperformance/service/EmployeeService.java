package com.globalsync.eliteperformance.service;

import com.globalsync.eliteperformance.entity.BonusRecord;
import com.globalsync.eliteperformance.entity.Employee;
import com.globalsync.eliteperformance.exception.EmployeeNotFoundException;
import com.globalsync.eliteperformance.repository.BonusRecordRepository;
import com.globalsync.eliteperformance.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository    employeeRepo;
    private final BonusRecordRepository bonusRepo;

    public EmployeeService(EmployeeRepository employeeRepo,
                           BonusRecordRepository bonusRepo) {
        this.employeeRepo = employeeRepo;
        this.bonusRepo    = bonusRepo;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    public Employee getEmployee(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found: " + id));
    }

    public List<BonusRecord> getMyBonusRecords(Long employeeId) {
        return bonusRepo.findByEmployeeId(employeeId);
    }

    public List<BonusRecord> getAllBonusRecords() {
        return bonusRepo.findAll();
    }

    public List<BonusRecord> getBonusRecordsForEmployee(Long employeeId) {

        employeeRepo.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found: " + employeeId));
        return bonusRepo.findByEmployeeId(employeeId);
    }
}
