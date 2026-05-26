package com.atiper.github;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GitHubService {
    private final GitHubClient gitHubClient;

    public GitHubService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    public RepositoriesResponse getRepositories(String username) {
        List<RepositoryDto> repositories = gitHubClient.getRepositories(username);
        return new RepositoriesResponse(repositories);
    }
}