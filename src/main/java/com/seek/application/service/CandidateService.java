package com.seek.application.service;

import com.seek.common.exception.BusinessException;
import com.seek.domain.model.Candidate;
import com.seek.domain.model.CandidateMetrics;
import com.seek.domain.port.in.CandidateUseCase;
import com.seek.domain.port.out.CandidateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class CandidateService implements CandidateUseCase {

    private final CandidateRepository repository;

    public CandidateService(CandidateRepository repository) {
        this.repository = repository;
    }

    @Override
    public Candidate register(Candidate candidate) {

        validateBusinessRules(candidate);
        return repository.save(candidate);
    }

    @Override
    public List<Candidate> findAll() {
        return repository.findAll();
    }

    @Override
    public CandidateMetrics calculateMetrics() {
        List<Candidate> candidates = repository.findAll();

        if (candidates.isEmpty()) {
            return new CandidateMetrics(0, 0, 0);
        }

        double average = candidates.stream()
                .mapToInt(Candidate::getAge)
                .average()
                .orElse(0);

        double variance = candidates.stream()
                .mapToDouble(c -> Math.pow(c.getAge() - average, 2))
                .average()
                .orElse(0);

        double standardDeviation = Math.sqrt(variance);

        int lifeExpectancy = (int) Math.round(80 - average);

        return new CandidateMetrics(
                round(average),
                round(standardDeviation),
                lifeExpectancy
        );
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public LocalDate calculateEstimatedDeathDate(LocalDate birthDate) {
        return birthDate.plusYears(80);
    }

    private void validateBusinessRules(Candidate candidate) {

        if (candidate.getBirthDate().isAfter(LocalDate.now())) {
            throw new BusinessException("Birth date cannot be in the future");
        }

        int calculatedAge = Period.between(candidate.getBirthDate(), LocalDate.now()).getYears();

        if (Math.abs(calculatedAge - candidate.getAge()) > 1) {
            throw new BusinessException("Age does not match birth date");
        }
    }

}


