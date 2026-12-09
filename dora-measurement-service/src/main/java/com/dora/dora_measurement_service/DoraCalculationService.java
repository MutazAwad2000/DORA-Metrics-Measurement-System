package com.dora.dora_measurement_service;

import org.springframework.stereotype.Service;

@Service
public class DoraCalculationService {

    public double calculateDeploymentFrequency(
            int successfulDeployments,
            int periodInDays) {

        if (periodInDays <= 0) {
            throw new IllegalArgumentException(
                "Period must be greater than zero"
            );
        }

        return (double) successfulDeployments / periodInDays;
    }
    public double calculateChangeFailureRate(
        int failedDeployments,
        int totalDeployments) {

    if (totalDeployments <= 0) {
        throw new IllegalArgumentException(
            "Total deployments must be greater than zero"
        );
    }

    return (double) failedDeployments / totalDeployments * 100;
}
public double calculateMeanTimeToRestore(
        double totalRecoveryTimeInHours,
        int incidents) {

    if (incidents <= 0) {
        throw new IllegalArgumentException(
            "Incidents must be greater than zero"
        );
    }

    return totalRecoveryTimeInHours / incidents;
}
public double calculateLeadTimeForChanges(
        double totalLeadTimeInHours,
        int changes) {

    if (changes <= 0) {
        throw new IllegalArgumentException(
            "Changes must be greater than zero"
        );
    }

    return totalLeadTimeInHours / changes;
}
}
