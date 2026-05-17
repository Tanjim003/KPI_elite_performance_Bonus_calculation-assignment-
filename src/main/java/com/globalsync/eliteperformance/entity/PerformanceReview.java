package com.globalsync.eliteperformance.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PerformanceReview {

    private Long          reviewId;
    private Long          employeeId;
    private int           reviewYear;

    private BigDecimal    taskCompletion;       // max 25
    private BigDecimal    attendance;           // max 15
    private BigDecimal    teamCollaboration;    // max 15
    private BigDecimal    problemSolving;       // max 15
    private BigDecimal    communication;        // max 10
    private BigDecimal    leadership;           // max 10
    private BigDecimal    clientSatisfaction;   // max 10

    private BigDecimal    totalKpiScore;
    private LocalDateTime reviewedAt;

    public PerformanceReview() {}

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public int getReviewYear() {
        return reviewYear;
    }

    public void setReviewYear(int reviewYear) {
        this.reviewYear = reviewYear;
    }

    public BigDecimal getTaskCompletion() {
        return taskCompletion;
    }

    public void setTaskCompletion(BigDecimal taskCompletion) {
        this.taskCompletion = taskCompletion;
    }

    public BigDecimal getAttendance() {
        return attendance;
    }

    public void setAttendance(BigDecimal attendance) {
        this.attendance = attendance;
    }

    public BigDecimal getTeamCollaboration() {
        return teamCollaboration;
    }

    public void setTeamCollaboration(BigDecimal teamCollaboration) {
        this.teamCollaboration = teamCollaboration;
    }

    public BigDecimal getProblemSolving() {
        return problemSolving;
    }

    public void setProblemSolving(BigDecimal problemSolving) {
        this.problemSolving = problemSolving;
    }

    public BigDecimal getCommunication() {
        return communication;
    }

    public void setCommunication(BigDecimal communication) {
        this.communication = communication;
    }

    public BigDecimal getLeadership() {
        return leadership;
    }

    public void setLeadership(BigDecimal leadership) {
        this.leadership = leadership;
    }

    public BigDecimal getClientSatisfaction() {
        return clientSatisfaction;
    }

    public void setClientSatisfaction(BigDecimal clientSatisfaction) {
        this.clientSatisfaction = clientSatisfaction;
    }

    public BigDecimal getTotalKpiScore() {
        return totalKpiScore;
    }

    public void setTotalKpiScore(BigDecimal totalKpiScore) {
        this.totalKpiScore = totalKpiScore;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }
}
