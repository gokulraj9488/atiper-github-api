package com.atiper.github;

import java.util.List;

public class RepositoriesResponse {
    private List<RepositoryDto> repositories;

    public RepositoriesResponse(List<RepositoryDto> repositories) {
        this.repositories = repositories;
    }

    public List<RepositoryDto> getRepositories() {
        return repositories;
    }
}