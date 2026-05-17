-- ═══════════════════════════════════════════════════════════════
--  ElitePerformance  –  Database Schema
-- ═══════════════════════════════════════════════════════════════

CREATE DATABASE IF NOT EXISTS elite_performance_db;
USE elite_performance_db;

-- ── employees ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS employees (
    employee_id      BIGINT          NOT NULL AUTO_INCREMENT,
    name             VARCHAR(150)    NOT NULL,
    designation      VARCHAR(100)    NOT NULL,
    base_salary      DECIMAL(15, 2)  NOT NULL,
    role             ENUM('EMPLOYEE','MANAGER','ADMIN') NOT NULL DEFAULT 'EMPLOYEE',
    last_promotion_date DATE         NULL,
    username         VARCHAR(80)     NOT NULL UNIQUE,
    password         VARCHAR(255)    NOT NULL,
    CONSTRAINT pk_employees PRIMARY KEY (employee_id)
);

-- ── performance_reviews ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS performance_reviews (
    review_id            BIGINT         NOT NULL AUTO_INCREMENT,
    employee_id          BIGINT         NOT NULL,
    review_year          INT            NOT NULL,
    task_completion      DECIMAL(5,2)   NOT NULL  COMMENT 'max 25',
    attendance           DECIMAL(5,2)   NOT NULL  COMMENT 'max 15',
    team_collaboration   DECIMAL(5,2)   NOT NULL  COMMENT 'max 15',
    problem_solving      DECIMAL(5,2)   NOT NULL  COMMENT 'max 15',
    communication        DECIMAL(5,2)   NOT NULL  COMMENT 'max 10',
    leadership           DECIMAL(5,2)   NOT NULL  COMMENT 'max 10',
    client_satisfaction  DECIMAL(5,2)   NOT NULL  COMMENT 'max 10',
    total_kpi_score      DECIMAL(6,2)   NOT NULL,
    reviewed_at          TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_performance_reviews PRIMARY KEY (review_id),
    CONSTRAINT fk_pr_employee         FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    CONSTRAINT uq_employee_year       UNIQUE (employee_id, review_year)
);

-- ── bonus_records ─────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS bonus_records (
    bonus_id            BIGINT          NOT NULL AUTO_INCREMENT,
    employee_id         BIGINT          NOT NULL,
    review_year         INT             NOT NULL,
    total_kpi_score     DECIMAL(6,2)    NOT NULL,
    category            ENUM('GOLD','SILVER','BRONZE','NONE') NOT NULL,
    bonus_percentage    DECIMAL(5,2)    NOT NULL,
    bonus_amount        DECIMAL(15,2)   NOT NULL,
    total_compensation  DECIMAL(15,2)   NOT NULL,
    created_at          TIMESTAMP       NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_bonus_records PRIMARY KEY (bonus_id),
    CONSTRAINT fk_br_employee   FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    CONSTRAINT uq_bonus_year    UNIQUE (employee_id, review_year)
);
