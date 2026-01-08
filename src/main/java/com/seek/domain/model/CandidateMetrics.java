package com.seek.domain.model;

public class CandidateMetrics {
    private final double averageAge;
    private final double standardDeviation;
    private final int estimatedLifeExpectancy;

    public CandidateMetrics(double averageAge, double standardDeviation, int estimatedLifeExpectancy) {
        this.averageAge = averageAge;
        this.standardDeviation = standardDeviation;
        this.estimatedLifeExpectancy = estimatedLifeExpectancy;
    }

    public double getAverageAge() {
        return averageAge;
    }

    public double getStandardDeviation() {
        return standardDeviation;
    }

    public int getEstimatedLifeExpectancy() {
        return estimatedLifeExpectancy;
    }
}
