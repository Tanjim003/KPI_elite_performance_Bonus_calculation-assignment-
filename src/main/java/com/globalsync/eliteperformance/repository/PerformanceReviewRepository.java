package com.globalsync.eliteperformance.repository;

import com.globalsync.eliteperformance.entity.PerformanceReview;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public class PerformanceReviewRepository {

    private final NamedParameterJdbcTemplate jdbc;

    public PerformanceReviewRepository(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    private static final RowMapper<PerformanceReview> ROW_MAPPER = new RowMapper<>() {
        @Override
        public PerformanceReview mapRow(ResultSet rs, int rowNum) throws SQLException {
            PerformanceReview r = new PerformanceReview();
            r.setReviewId(rs.getLong("review_id"));
            r.setEmployeeId(rs.getLong("employee_id"));
            r.setReviewYear(rs.getInt("review_year"));
            r.setTaskCompletion(rs.getBigDecimal("task_completion"));
            r.setAttendance(rs.getBigDecimal("attendance"));
            r.setTeamCollaboration(rs.getBigDecimal("team_collaboration"));
            r.setProblemSolving(rs.getBigDecimal("problem_solving"));
            r.setCommunication(rs.getBigDecimal("communication"));
            r.setLeadership(rs.getBigDecimal("leadership"));
            r.setClientSatisfaction(rs.getBigDecimal("client_satisfaction"));
            r.setTotalKpiScore(rs.getBigDecimal("total_kpi_score"));
            Timestamp ts = rs.getTimestamp("reviewed_at");
            if (ts != null) r.setReviewedAt(ts.toLocalDateTime());
            return r;
        }
    };


    public PerformanceReview save(PerformanceReview review) {
        String sql = """
                INSERT INTO performance_reviews
                    (employee_id, review_year,
                     task_completion, attendance, team_collaboration,
                     problem_solving, communication, leadership,
                     client_satisfaction, total_kpi_score)
                VALUES
                    (:employeeId, :reviewYear,
                     :taskCompletion, :attendance, :teamCollaboration,
                     :problemSolving, :communication, :leadership,
                     :clientSatisfaction, :totalKpiScore)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId",        review.getEmployeeId())
                .addValue("reviewYear",        review.getReviewYear())
                .addValue("taskCompletion",    review.getTaskCompletion())
                .addValue("attendance",        review.getAttendance())
                .addValue("teamCollaboration", review.getTeamCollaboration())
                .addValue("problemSolving",    review.getProblemSolving())
                .addValue("communication",     review.getCommunication())
                .addValue("leadership",        review.getLeadership())
                .addValue("clientSatisfaction",review.getClientSatisfaction())
                .addValue("totalKpiScore",     review.getTotalKpiScore());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        review.setReviewId(keyHolder.getKey().longValue());
        return review;
    }

    public boolean existsByEmployeeIdAndYear(Long employeeId, int year) {
        String sql = "SELECT COUNT(*) FROM performance_reviews " +
                     "WHERE employee_id = :empId AND review_year = :year";
        Integer count = jdbc.queryForObject(sql,
                new MapSqlParameterSource("empId", employeeId).addValue("year", year),
                Integer.class);
        return count != null && count > 0;
    }

    public List<PerformanceReview> findByEmployeeId(Long employeeId) {
        String sql = "SELECT * FROM performance_reviews WHERE employee_id = :empId " +
                     "ORDER BY review_year DESC";
        return jdbc.query(sql,
                new MapSqlParameterSource("empId", employeeId), ROW_MAPPER);
    }

    public Optional<PerformanceReview> findByEmployeeIdAndYear(Long employeeId, int year) {
        String sql = "SELECT * FROM performance_reviews " +
                     "WHERE employee_id = :empId AND review_year = :year";
        List<PerformanceReview> results = jdbc.query(sql,
                new MapSqlParameterSource("empId", employeeId).addValue("year", year),
                ROW_MAPPER);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
}
