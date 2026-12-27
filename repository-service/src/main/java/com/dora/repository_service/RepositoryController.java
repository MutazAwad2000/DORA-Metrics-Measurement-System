
package com.dora.repository_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/repositories")
@CrossOrigin
public class RepositoryController {

    private final RepositoryRepository repositoryRepository;

    public RepositoryController(RepositoryRepository repositoryRepository) {
        this.repositoryRepository = repositoryRepository;
    }

    @PostMapping
    public Repository createRepository(@RequestBody Repository repository) {
        return repositoryRepository.save(repository);
    }

    @GetMapping
    public List<Repository> getAllRepositories() {
        return repositoryRepository.findAll();
    }

    @GetMapping("/{id}")
    public Repository getRepositoryById(@PathVariable Long id) {
        return repositoryRepository.findById(id).orElse(null);
    }
}
