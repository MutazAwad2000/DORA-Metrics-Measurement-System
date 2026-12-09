package com.dora.dora_measurement_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/metrics")
@CrossOrigin
public class DoraMetricController {

    private final DoraMetricRepository metricRepository;

    public DoraMetricController(DoraMetricRepository metricRepository) {
        this.metricRepository = metricRepository;
    }

    @PostMapping
    public DoraMetric createMetric(@RequestBody DoraMetric metric) {
        return metricRepository.save(metric);
    }

    @GetMapping
    public List<DoraMetric> getAllMetrics() {
        return metricRepository.findAll();
    }

    @GetMapping("/{id}")
    public DoraMetric getMetricById(@PathVariable Long id) {
        return metricRepository.findById(id).orElse(null);
    }
}