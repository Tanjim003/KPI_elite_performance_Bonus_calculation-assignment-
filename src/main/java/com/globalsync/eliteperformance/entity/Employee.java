package com.globalsync.eliteperformance.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {

    private Long       employeeId;
    private String     name;
    private String     designation;
    private BigDecimal baseSalary;
    private String     role;           // EMPLOYEE | MANAGER | ADMIN
    private LocalDate  lastPromotionDate;
    private String     username;
    private String     password;       // BCrypt hash

    // ── Constructors ──────────────────────────────────────────────
    public Employee() {}

    // ── Getters & Setters ─────────────────────────────────────────
    public Long getEmployeeId()                        { return employeeId; }
    public void setEmployeeId(Long employeeId)         { this.employeeId = employeeId; }

    public String getName()                            { return name; }
    public void setName(String name)                   { this.name = name; }

    public String getDesignation()                     { return designation; }
    public void setDesignation(String designation)     { this.designation = designation; }

    public BigDecimal getBaseSalary()                  { return baseSalary; }
    public void setBaseSalary(BigDecimal baseSalary)   { this.baseSalary = baseSalary; }

    public String getRole()                            { return role; }
    public void setRole(String role)                   { this.role = role; }

    public LocalDate getLastPromotionDate()                        { return lastPromotionDate; }
    public void setLastPromotionDate(LocalDate lastPromotionDate)  { this.lastPromotionDate = lastPromotionDate; }

    public String getUsername()                        { return username; }
    public void setUsername(String username)           { this.username = username; }

    public String getPassword()                        { return password; }
    public void setPassword(String password)           { this.password = password; }

    @Override
    public String toString() {
        return "Employee{id=" + employeeId + ", name='" + name + "', role='" + role + "'}";
    }
}
