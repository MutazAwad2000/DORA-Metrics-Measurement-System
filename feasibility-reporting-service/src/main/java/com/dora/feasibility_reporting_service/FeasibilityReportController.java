package com.dora.feasibility_reporting_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin
public class FeasibilityReportController {

    private final FeasibilityReportRepository repository;

    public FeasibilityReportController(FeasibilityReportRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public FeasibilityReport createReport(@RequestBody FeasibilityReport report) {
        return repository.save(report);
    }

    @GetMapping
    public List<FeasibilityReport> getAllReports() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public FeasibilityReport getReportById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
}