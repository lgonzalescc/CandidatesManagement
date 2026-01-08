package com.seek.infrastructure.persistence.adapter;

import com.seek.domain.model.Candidate;
import com.seek.domain.port.out.CandidateRepository;
import com.seek.infrastructure.persistence.entity.CandidateEntity;
import com.seek.infrastructure.persistence.repository.JpaCandidateRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CandidateRepositoryAdapter implements CandidateRepository {

    private final JpaCandidateRepository jpaRepository;

    public CandidateRepositoryAdapter(JpaCandidateRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Candidate save(Candidate candidate) {
        CandidateEntity entity = toEntity(candidate);
        CandidateEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public List<Candidate> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private CandidateEntity toEntity(Candidate candidate) {
        return new CandidateEntity(
                candidate.getName(),
                candidate.getLastName(),
                candidate.getAge(),
                candidate.getBirthDate()
        );
    }

    private Candidate toDomain(CandidateEntity entity) {
        return new Candidate(
                entity.getId(),
                entity.getName(),
                entity.getLastName(),
                entity.getAge(),
                entity.getBirthDate()
        );
    }

}
