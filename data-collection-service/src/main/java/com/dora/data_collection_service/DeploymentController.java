package com.dora.data_collection_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/deployments")
@CrossOrigin
public class DeploymentController {

    private final DeploymentRepository deploymentRepository;

    public DeploymentController(DeploymentRepository deploymentRepository) {
        this.deploymentRepository = deploymentRepository;
    }

    @PostMapping
    public Deployment createDeployment(@RequestBody Deployment deployment) {
        return deploymentRepository.save(deployment);
    }

    @GetMapping
    public List<Deployment> getAllDeployments() {
        return deploymentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Deployment getDeploymentById(@PathVariable Long id) {
        return deploymentRepository.findById(id).orElse(null);
    }
}