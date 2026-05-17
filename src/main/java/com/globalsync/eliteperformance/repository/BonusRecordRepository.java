package com.globalsync.eliteperformance.repository;

import com.globalsync.eliteperformance.entity.BonusRecord;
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
public class BonusRecordRepository {

    private final NamedParameterJdbcTemplate jdbc;

    public BonusRecordRepository(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // ── Row Mapper ────────────────────────────────────────────────
    private static final RowMapper<BonusRecord> ROW_MAPPER = new RowMapper<>() {
        @Override
        public BonusRecord mapRow(ResultSet rs, int rowNum) throws SQLException {
            BonusRecord b = new BonusRecord();
            b.setBonusId(rs.getLong("bonus_id"));
            b.setEmployeeId(rs.getLong("employee_id"));
            b.setReviewYear(rs.getInt("review_year"));
            b.setTotalKpiScore(rs.getBigDecimal("total_kpi_score"));
            b.setCategory(rs.getString("category"));
            b.setBonusPercentage(rs.getBigDecimal("bonus_percentage"));
            b.setBonusAmount(rs.getBigDecimal("bonus_amount"));
            b.setTotalCompensation(rs.getBigDecimal("total_compensation"));
            Timestamp ts = rs.getTimestamp("created_at");
            if (ts != null) b.setCreatedAt(ts.toLocalDateTime());
            return b;
        }
    };


    public BonusRecord save(BonusRecord record) {
        String sql = """
                INSERT INTO bonus_records
                    (employee_id, review_year, total_kpi_score, category,
                     bonus_percentage, bonus_amount, total_compensation)
                VALUES
                    (:employeeId, :reviewYear, :totalKpiScore, :category,
                     :bonusPercentage, :bonusAmount, :totalCompensation)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId",       record.getEmployeeId())
                .addValue("reviewYear",       record.getReviewYear())
                .addValue("totalKpiScore",    record.getTotalKpiScore())
                .addValue("category",         record.getCategory())
                .addValue("bonusPercentage",  record.getBonusPercentage())
                .addValue("bonusAmount",      record.getBonusAmount())
                .addValue("totalCompensation",record.getTotalCompensation());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        record.setBonusId(keyHolder.getKey().longValue());
        return record;
    }

    public List<BonusRecord> findByEmployeeId(Long employeeId) {
        String sql = "SELECT * FROM bonus_records WHERE employee_id = :empId " +
                     "ORDER BY review_year DESC";
        return jdbc.query(sql,
                new MapSqlParameterSource("empId", employeeId), ROW_MAPPER);
    }

    public List<BonusRecord> findAll() {
        String sql = "SELECT * FROM bonus_records ORDER BY review_year DESC, employee_id";
        return jdbc.query(sql, new MapSqlParameterSource(), ROW_MAPPER);
    }

    public Optional<BonusRecord> findByEmployeeIdAndYear(Long employeeId, int year) {
        String sql = "SELECT * FROM bonus_records " +
                     "WHERE employee_id = :empId AND review_year = :year";
        List<BonusRecord> results = jdbc.query(sql,
                new MapSqlParameterSource("empId", employeeId).addValue("year", year),
                ROW_MAPPER);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }
}
