package com.dora.dora_measurement_service;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculations")
public class DoraCalculationController {

    private final DoraCalculationService calculationService;

    public DoraCalculationController(
            DoraCalculationService calculationService) {
        this.calculationService = calculationService;
    }

    @GetMapping("/deployment-frequency")
    public double calculateDeploymentFrequency(
            @RequestParam int successfulDeployments,
            @RequestParam int periodInDays) {

        return calculationService.calculateDeploymentFrequency(
                successfulDeployments,
                periodInDays
        );
    }
    @GetMapping("/change-failure-rate")
public double calculateChangeFailureRate(
        @RequestParam int failedDeployments,
        @RequestParam int totalDeployments) {

    return calculationService.calculateChangeFailureRate(
            failedDeployments,
            totalDeployments
    );
}
@GetMapping("/mttr")
public double calculateMeanTimeToRestore(
        @RequestParam double totalRecoveryTimeInHours,
        @RequestParam int incidents) {

    return calculationService.calculateMeanTimeToRestore(
            totalRecoveryTimeInHours,
            incidents
    );
}
@GetMapping("/lead-time")
public double calculateLeadTimeForChanges(
        @RequestParam double totalLeadTimeInHours,
        @RequestParam int changes) {

    return calculationService.calculateLeadTimeForChanges(
            totalLeadTimeInHours,
            changes
    );
}
}