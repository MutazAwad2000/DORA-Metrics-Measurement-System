
package com.dora.feasibility_reporting_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FeasibilityReportingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeasibilityReportingServiceApplication.class, args);
    }

}
