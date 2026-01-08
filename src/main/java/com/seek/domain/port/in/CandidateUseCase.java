package com.seek.domain.port.in;

import com.seek.domain.model.Candidate;
import com.seek.domain.model.CandidateMetrics;
import com.seek.infrastructure.web.dto.CandidateResponse;

import java.time.LocalDate;
import java.util.List;

public interface CandidateUseCase {
    Candidate register (Candidate candidate);
    List<Candidate> findAll();
    CandidateMetrics calculateMetrics();
    LocalDate calculateEstimatedDeathDate(LocalDate birthDate);
}
