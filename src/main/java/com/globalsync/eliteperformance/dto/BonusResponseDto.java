package com.globalsync.eliteperformance.dto;

import java.math.BigDecimal;


public class BonusResponseDto {

    private Long  employeeId;
    private String employeeName;
    private String  designation;
    private int  reviewYear;


    private BigDecimal taskCompletion;
    private BigDecimal attendance;
    private BigDecimal teamCollaboration;
    private BigDecimal problemSolving;
    private BigDecimal communication;
    private BigDecimal leadership;
    private BigDecimal clientSatisfaction;
    private BigDecimal totalKpiScore;

    private String     category;
    private BigDecimal bonusPercentage;
    private BigDecimal baseSalary;
    private BigDecimal bonusAmount;
    private BigDecimal totalCompensation;


    private String message;


    public Long getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(Long v) {
        this.employeeId = v;
    }

    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String v) {
        this.employeeName = v;
    }

    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String v){
        this.designation = v;
    }

    public int getReviewYear() {
        return reviewYear;
    }
    public void setReviewYear(int v) {
        this.reviewYear = v;
    }

    public BigDecimal getTaskCompletion()   {
        return taskCompletion;
    }
    public void setTaskCompletion(BigDecimal v) {
        this.taskCompletion = v;
    }

    public BigDecimal getAttendance() {
        return attendance;
    }
    public void setAttendance(BigDecimal v)  {
        this.attendance = v;
    }

    public BigDecimal getTeamCollaboration()  {
        return teamCollaboration;
    }
    public void setTeamCollaboration(BigDecimal v){
        this.teamCollaboration = v;
    }

    public BigDecimal getProblemSolving()  {
        return problemSolving;
    }
    public void setProblemSolving(BigDecimal v) {
        this.problemSolving = v;
    }

    public BigDecimal getCommunication()   {
        return communication;
    }
    public void setCommunication(BigDecimal v) {
        this.communication = v;
    }

    public BigDecimal getLeadership() {
        return leadership;
    }
    public void setLeadership(BigDecimal v)  {
        this.leadership = v;
    }

    public BigDecimal getClientSatisfaction()  {
        return clientSatisfaction;
    }
    public void setClientSatisfaction(BigDecimal v) {
        this.clientSatisfaction = v;
    }

    public BigDecimal getTotalKpiScore() {
        return totalKpiScore;
    }
    public void setTotalKpiScore(BigDecimal v)  {
        this.totalKpiScore = v;
    }

    public String getCategory() { return category; }
    public void setCategory(String v) { this.category = v; }

    public BigDecimal getBonusPercentage(){ return bonusPercentage; }
    public void setBonusPercentage(BigDecimal v) { this.bonusPercentage = v; }

    public BigDecimal getBaseSalary() { return baseSalary; }
    public void setBaseSalary(BigDecimal v)  { this.baseSalary = v; }

    public BigDecimal getBonusAmount(){ return bonusAmount; }
    public void setBonusAmount(BigDecimal v) { this.bonusAmount = v; }

    public BigDecimal getTotalCompensation(){ return totalCompensation; }
    public void setTotalCompensation(BigDecimal v){ this.totalCompensation = v; }

    public String getMessage(){ return message; }
    public void setMessage(String v){ this.message = v; }
}
