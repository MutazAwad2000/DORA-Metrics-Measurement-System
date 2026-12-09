package com.dora.feasibility_reporting_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FeasibilityReportRepository
        extends JpaRepository<FeasibilityReport, Long> {
}