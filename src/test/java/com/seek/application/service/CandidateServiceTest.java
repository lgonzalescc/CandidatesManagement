package com.seek.application.service;

import com.seek.common.exception.BusinessException;
import com.seek.domain.model.Candidate;
import com.seek.domain.model.CandidateMetrics;
import com.seek.domain.port.out.CandidateRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CandidateServiceTest {

    @Mock
    private CandidateRepository repository;

    @InjectMocks
    private CandidateService service;

    @Test
    void shouldRegisterCandidateSuccessfully() {

        Candidate candidate = new Candidate(
                "Luis",
                "Gonzales",
                30,
                LocalDate.of(1994, 5, 10)
        );

        when(repository.save(any())).thenReturn(candidate);

        Candidate saved = service.register(candidate);

        assertNotNull(saved);
        assertEquals("Luis", saved.getName());
        verify(repository).save(candidate);
    }

    @Test
    void shouldThrowBusinessExceptionWhenAgeDoesNotMatchBirthDate() {

        Candidate candidate = new Candidate(
                "Luis",
                "Gonzales",
                50,
                LocalDate.of(2005, 1, 1)
        );

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> service.register(candidate)
        );

        assertEquals("Age does not match birth date", exception.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void shouldCalculateCandidateMetrics() {

        List<Candidate> candidates = List.of(
                new Candidate("A", "One", 20, LocalDate.of(2004, 1, 1)),
                new Candidate("B", "Two", 30, LocalDate.of(1994, 1, 1)),
                new Candidate("C", "Three", 40, LocalDate.of(1984, 1, 1))
        );

        when(repository.findAll()).thenReturn(candidates);

        CandidateMetrics metrics = service.calculateMetrics();

        assertEquals(30.0, metrics.getAverageAge());
        assertTrue(metrics.getStandardDeviation() > 0);
    }

    @Test
    void shouldEstimateDeathDateCorrectly() {

        LocalDate birthDate = LocalDate.of(1994, 5, 10);
        LocalDate estimated = service.calculateEstimatedDeathDate(birthDate);
        assertEquals(LocalDate.of(2074, 5, 10), estimated);
    }
}
