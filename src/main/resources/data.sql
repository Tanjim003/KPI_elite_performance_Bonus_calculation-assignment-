-- ═══════════════════════════════════════════════════════════════
--  ElitePerformance  –  Seed Data
--  Passwords are BCrypt-encoded: admin123 / manager123 / emp123
-- ═══════════════════════════════════════════════════════════════

INSERT IGNORE INTO employees
    (name, designation, base_salary, role, last_promotion_date, username, password)
VALUES
    ('Alice Rahman',  'System Administrator', 80000.00, 'ADMIN',
     '2023-01-15', 'alice.admin',
     '$2a$12$K9bXq1z2vY4P7WnRt3S6IOe8yD5A/XkUB1LcMjFhGzTqE0NwCpI.2'),

    ('Bob Karim',     'Senior Manager',       65000.00, 'MANAGER',
     '2024-03-10', 'bob.manager',
     '$2a$12$vXj8PqW3nY6R1sT5uI2OEeDlA4C7/ZkFb9MeNgHoJwUsK0LrGqB.6'),

    ('Carol Hossain', 'Software Engineer',    50000.00, 'EMPLOYEE',
     '2023-07-20', 'carol.emp',
     '$2a$12$mZn2QrX5wY8S3tU1vJ4PHfOgB6E9/AkDc0LbNiImKyTpFh7MeDa.0'),

    ('David Islam',   'Logistics Analyst',    45000.00, 'EMPLOYEE',
     '2022-11-05', 'david.emp',
     '$2a$12$mZn2QrX5wY8S3tU1vJ4PHfOgB6E9/AkDc0LbNiImKyTpFh7MeDa.0');

-- Credentials summary:
--   alice.admin   / admin123   → ADMIN
--   bob.manager   / manager123 → MANAGER  (password hash differs – see SecurityConfig)
--   carol.emp     / emp123     → EMPLOYEE
--   david.emp     / emp123     → EMPLOYEE
