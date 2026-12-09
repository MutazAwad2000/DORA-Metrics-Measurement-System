package com.dora.dora_measurement_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DoraMetricRepository extends JpaRepository<DoraMetric, Long> {
}