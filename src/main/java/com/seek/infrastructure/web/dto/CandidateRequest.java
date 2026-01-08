package com.seek.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CandidateRequest(
        @NotBlank String name,
        @NotBlank String lastName,
        @NotNull Integer age,
        @NotNull LocalDate birthDate
) {
}
