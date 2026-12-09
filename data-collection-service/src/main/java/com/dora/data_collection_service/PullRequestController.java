package com.dora.data_collection_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pull-requests")
@CrossOrigin
public class PullRequestController {

    private final PullRequestRepository pullRequestRepository;

    public PullRequestController(PullRequestRepository pullRequestRepository) {
        this.pullRequestRepository = pullRequestRepository;
    }

    @PostMapping
    public PullRequest createPullRequest(@RequestBody PullRequest pullRequest) {
        return pullRequestRepository.save(pullRequest);
    }

    @GetMapping
    public List<PullRequest> getAllPullRequests() {
        return pullRequestRepository.findAll();
    }

    @GetMapping("/{id}")
    public PullRequest getPullRequestById(@PathVariable Long id) {
        return pullRequestRepository.findById(id).orElse(null);
    }
}