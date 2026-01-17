package org.example.repository;

import org.example.model.CaseSummary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ActivitiCaseRepository {

    private final JdbcTemplate jdbcTemplate;

    public ActivitiCaseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public CaseSummary findCaseSummary(String caseId) {
        String sql = """
            SELECT
                ID_ as case_id,
                BUSINESS_KEY_ as business_key,
                STATE_ as state,
                START_TIME_ as start_time,
                END_TIME_ as end_time
            FROM ACT_HI_PROCINST
            WHERE ID_ = ?
        """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new CaseSummary(
                        rs.getString("case_id"),
                        rs.getString("business_key"),
                        rs.getString("state"),
                        rs.getTimestamp("start_time").toLocalDateTime(),
                        rs.getTimestamp("end_time") != null
                                ? rs.getTimestamp("end_time").toLocalDateTime()
                                : null
                ), caseId);
    }
}