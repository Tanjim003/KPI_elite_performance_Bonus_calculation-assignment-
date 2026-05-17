package com.globalsync.eliteperformance.repository;

import com.globalsync.eliteperformance.entity.Employee;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {

    private final NamedParameterJdbcTemplate jdbc;

    public EmployeeRepository(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    private static final RowMapper<Employee> ROW_MAPPER = new RowMapper<>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee e = new Employee();
            e.setEmployeeId(rs.getLong("employee_id"));
            e.setName(rs.getString("name"));
            e.setDesignation(rs.getString("designation"));
            e.setBaseSalary(rs.getBigDecimal("base_salary"));
            e.setRole(rs.getString("role"));
            Date d = rs.getDate("last_promotion_date");
            if (d != null) e.setLastPromotionDate(d.toLocalDate());
            e.setUsername(rs.getString("username"));
            e.setPassword(rs.getString("password"));
            return e;
        }
    };


    public Optional<Employee> findById(Long id) {
        String sql = "SELECT * FROM employees WHERE employee_id = :id";
        List<Employee> results = jdbc.query(sql,
                new MapSqlParameterSource("id", id), ROW_MAPPER);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    public Optional<Employee> findByUsername(String username) {
        String sql = "SELECT * FROM employees WHERE username = :username";
        List<Employee> results = jdbc.query(sql,
                new MapSqlParameterSource("username", username), ROW_MAPPER);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    public List<Employee> findAll() {
        String sql = "SELECT * FROM employees ORDER BY employee_id";
        return jdbc.query(sql, new MapSqlParameterSource(), ROW_MAPPER);
    }

    public Employee save(Employee employee) {
        String sql = """
                INSERT INTO employees
                    (name, designation, base_salary, role, last_promotion_date, username, password)
                VALUES
                    (:name, :designation, :baseSalary, :role, :lastPromotionDate, :username, :password)
                """;
        MapSqlParameterSource params = buildParams(employee);
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        employee.setEmployeeId(keyHolder.getKey().longValue());
        return employee;
    }

    public int updateLastPromotionDate(Long employeeId, java.time.LocalDate date) {
        String sql = "UPDATE employees SET last_promotion_date = :date WHERE employee_id = :id";
        return jdbc.update(sql,
                new MapSqlParameterSource("date", date).addValue("id", employeeId));
    }

    private MapSqlParameterSource buildParams(Employee e) {
        return new MapSqlParameterSource()
                .addValue("name", e.getName())
                .addValue("designation",e.getDesignation())
                .addValue("baseSalary", e.getBaseSalary())
                .addValue("role", e.getRole())
                .addValue("lastPromotionDate", e.getLastPromotionDate())
                .addValue("username", e.getUsername())
                .addValue("password", e.getPassword());
    }
}
