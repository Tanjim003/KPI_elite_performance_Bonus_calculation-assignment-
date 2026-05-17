package com.globalsync.eliteperformance.dto;

import jakarta.validation.constraints.*;


public class KpiRequestDto {

    @NotNull(message = "Employee ID is required")
    @Positive(message = "Employee ID must be positive")
    private Long employeeId;

    @NotNull(message = "Review year is required")
    @Min(value = 2000, message = "Review year must be 2000 or later")
    @Max(value = 2100, message = "Review year must be 2100 or earlier")
    private Integer reviewYear;


    @NotNull @DecimalMin("0.0") @DecimalMax("25.0")
    private Double taskCompletion;

    @NotNull @DecimalMin("0.0") @DecimalMax("15.0")
    private Double attendance;

    @NotNull @DecimalMin("0.0") @DecimalMax("15.0")
    private Double teamCollaboration;

    @NotNull @DecimalMin("0.0") @DecimalMax("15.0")
    private Double problemSolving;

    @NotNull @DecimalMin("0.0") @DecimalMax("10.0")
    private Double communication;

    @NotNull @DecimalMin("0.0") @DecimalMax("10.0")
    private Double leadership;

    @NotNull @DecimalMin("0.0") @DecimalMax("10.0")
    private Double clientSatisfaction;


    public Long getEmployeeId()  { return employeeId; }
    public void setEmployeeId(Long employeeId){ this.employeeId = employeeId; }

    public Integer getReviewYear() { return reviewYear; }
    public void setReviewYear(Integer reviewYear) { this.reviewYear = reviewYear; }

    public Double getTaskCompletion(){ return taskCompletion; }
    public void setTaskCompletion(Double v) { this.taskCompletion = v; }

    public Double getAttendance() { return attendance; }
    public void setAttendance(Double v){ this.attendance = v; }

    public Double getTeamCollaboration(){ return teamCollaboration; }
    public void setTeamCollaboration(Double v){ this.teamCollaboration = v; }

    public Double getProblemSolving() { return problemSolving; }
    public void setProblemSolving(Double v){ this.problemSolving = v; }

    public Double getCommunication() { return communication; }
    public void setCommunication(Double v) { this.communication = v; }

    public Double getLeadership(){ return leadership; }
    public void setLeadership(Double v)  { this.leadership = v; }

    public Double getClientSatisfaction() { return clientSatisfaction; }
    public void setClientSatisfaction(Double v) { this.clientSatisfaction = v; }
}
