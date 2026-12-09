package com.dora.data_collection_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/commits")
@CrossOrigin
public class CommitController {

    private final CommitRepository commitRepository;

    public CommitController(CommitRepository commitRepository) {
        this.commitRepository = commitRepository;
    }

    @PostMapping
    public Commit createCommit(@RequestBody Commit commit) {
        return commitRepository.save(commit);
    }

    @GetMapping
    public List<Commit> getAllCommits() {
        return commitRepository.findAll();
    }

    @GetMapping("/{id}")
    public Commit getCommitById(@PathVariable Long id) {
        return commitRepository.findById(id).orElse(null);
    }
}