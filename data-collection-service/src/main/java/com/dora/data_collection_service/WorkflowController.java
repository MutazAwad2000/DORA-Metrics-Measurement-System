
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
    private final RestClient repositoryClient;
    private final RestClient githubClient;

    public WorkflowController(
            WorkflowRepository workflowRepository,
            RestClient.Builder restClientBuilder) {

        this.workflowRepository = workflowRepository;

        this.repositoryClient = restClientBuilder
                .baseUrl("http://repository-service")
                .build();

        this.githubClient = RestClient.builder()
                .baseUrl("https://api.github.com")
                .defaultHeader("Accept", "application/vnd.github+json")
                .defaultHeader("X-GitHub-Api-Version", "2022-11-28")
                .build();
    }

    @PostMapping
    public Workflow createWorkflow(@RequestBody Workflow workflow) {

        getRepository(workflow.getRepositoryId());

        return workflowRepository.save(workflow);
    }

    @PostMapping("/collect/{repositoryId}")
    public List<Workflow> collectWorkflows(
            @PathVariable Long repositoryId) {

        RepositoryInfo repository = getRepository(repositoryId);

        try {
            GithubResponse response = githubClient.get()
                    .uri("/repos/{owner}/{name}/actions/runs?per_page=100",
                            repository.owner(), repository.name())
                    .retrieve()
                    .body(GithubResponse.class);

            if (response == null || response.workflow_runs() == null) {
                return List.of();
            }

            List<Workflow> collected = response.workflow_runs()
                    .stream()
                    .map(run -> {
                        Workflow workflow = new Workflow();

                        workflow.setRepositoryId(repositoryId);
                        workflow.setWorkflowName(run.name());
                        workflow.setStatus(run.status());
                        workflow.setConclusion(run.conclusion());
                        workflow.setCreatedAt(run.created_at());

                        return workflowRepository.save(workflow);
                    })
                    .toList();

            return collected;

        } catch (Exception ex) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "GitHub data collection failed: " + ex.getMessage()
            );
        }
    }

    @GetMapping
    public List<Workflow> getAllWorkflows() {
        return workflowRepository.findAll();
    }

    @GetMapping("/{id}")
    public Workflow getWorkflowById(@PathVariable Long id) {
        return workflowRepository.findById(id).orElse(null);
    }

    private RepositoryInfo getRepository(Long repositoryId) {

        try {
            RepositoryInfo repository = repositoryClient.get()
                    .uri("/api/repositories/{id}", repositoryId)
                    .retrieve()
                    .body(RepositoryInfo.class);

            if (repository == null) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Repository not found"
                );
            }

            return repository;

        } catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Repository not found"
            );
        }
    }

    public record RepositoryInfo(
            Long id,
            String githubUrl,
            String owner,
            String name
    ) {}

    public record GithubResponse(
            List<GithubRun> workflow_runs
    ) {}

    public record GithubRun(
            String name,
            String status,
            String conclusion,
            String created_at
    ) {}
}
