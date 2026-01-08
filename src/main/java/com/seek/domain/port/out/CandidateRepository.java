package com.seek.domain.port.out;

import com.seek.domain.model.Candidate;
import com.seek.infrastructure.web.dto.CandidateResponse;

import java.util.List;

public interface CandidateRepository {
    Candidate save(Candidate candidate);
    List<Candidate> findAll();

}
