package com.seek.infrastructure.web.dto;

public record CandidateMetricsResponse(
        double averageAge,
        double standardDeviation,
        int estimatedLifeExpectancy
) {
}
