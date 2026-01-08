package com.seek.infrastructure.web.dto;

import java.time.LocalDate;

public record CandidateResponse(
        Long id,
        String name,
        String lastName,
        Integer age,
        LocalDate birthDate,
        LocalDate estimatedDeathDate
) {
    public static CandidateResponse fromDomain(Long id, String name, String lastName, Integer age, LocalDate birthDate, LocalDate estimatedDeathDate) {
        return new CandidateResponse(id, name, lastName, age, birthDate, estimatedDeathDate);
    }
}
