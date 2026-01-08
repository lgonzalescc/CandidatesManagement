package com.seek.infrastructure.web;

import com.seek.domain.model.Candidate;
import com.seek.domain.port.in.CandidateUseCase;
import com.seek.infrastructure.web.dto.CandidateMetricsResponse;
import com.seek.infrastructure.web.dto.CandidateRequest;
import com.seek.infrastructure.web.dto.CandidateResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    private final CandidateUseCase candidateUseCase;

    public CandidateController(CandidateUseCase candidateUseCase) {
        this.candidateUseCase = candidateUseCase;
    }

    @Operation(summary = "Create a new candidate")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Candidate created successfully"),
            @ApiResponse(responseCode = "422", description = "Business validation error"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CandidateResponse create(@RequestBody @Valid CandidateRequest request) {
        Candidate candidate = new Candidate(request.name(), request.lastName(), request.age(), request.birthDate());
        Candidate saved = candidateUseCase.register(candidate);
        return CandidateResponse.fromDomain(
                saved.getId(),
                saved.getName(),
                saved.getLastName(),
                saved.getAge(),
                saved.getBirthDate(),
                candidateUseCase.calculateEstimatedDeathDate(saved.getBirthDate())
        );
    }

    @Operation(summary = "List all candidates with derived data")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Candidates retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @GetMapping
    public List<CandidateResponse> list() {
        List<Candidate> candidates = candidateUseCase.findAll();
        return candidates.stream()
                .map(candidate -> {
                    LocalDate estimatedDeathDate = candidateUseCase.calculateEstimatedDeathDate(candidate.getBirthDate());
                    return CandidateResponse.fromDomain(
                            candidate.getId(),
                            candidate.getName(),
                            candidate.getLastName(),
                            candidate.getAge(),
                            candidate.getBirthDate(),
                            estimatedDeathDate
                    );
                })
                .toList();
    }


    @Operation(summary = "Get candidate age metrics")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Metrics calculated successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @GetMapping("/metrics")
    public CandidateMetricsResponse metrics() {

        var metrics = candidateUseCase.calculateMetrics();

        return new CandidateMetricsResponse(
                metrics.getAverageAge(),
                metrics.getStandardDeviation(),
                metrics.getEstimatedLifeExpectancy()
        );
    }
}
