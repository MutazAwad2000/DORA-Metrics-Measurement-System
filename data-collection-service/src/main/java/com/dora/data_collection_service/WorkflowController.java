
package com.dora.data_collection_service;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/workflows")
@CrossOrigin
public class WorkflowController {

    private final WorkflowRepository workflowRepository;
    private final RestClient restClient;

    public WorkflowController(
            WorkflowRepository workflowRepository,
            RestClient.Builder restClientBuilder) {

        this.workflowRepository = workflowRepository;
        this.restClient = restClientBuilder
                .baseUrl("http://repository-service")
                .build();
    }

    @PostMapping
    public Workflow createWorkflow(@RequestBody Workflow workflow) {

        try {
            RepositoryInfo repository = restClient.get()
                    .uri("/api/repositories/{id}", workflow.getRepositoryId())
                    .retrieve()
                    .body(RepositoryInfo.class);

            if (repository == null) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Repository not found"
                );
            }

        } catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Repository not found"
            );
        }

        return workflowRepository.save(workflow);
    }

    @GetMapping
    public List<Workflow> getAllWorkflows() {
        return workflowRepository.findAll();
    }

    @GetMapping("/{id}")
    public Workflow getWorkflowById(@PathVariable Long id) {
        return workflowRepository.findById(id).orElse(null);
    }

    public record RepositoryInfo(
            Long id,
            String githubUrl,
            String owner,
            String name
    ) {}
}
