package org.example.model;

import java.time.LocalDateTime;

public record CaseSummary(
        String caseId,
        String businessKey,
        String state,
        LocalDateTime startTime,
        LocalDateTime endTime
) {}