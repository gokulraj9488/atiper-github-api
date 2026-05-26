package com.atiper.github;

import java.util.List;

public class RepositoryDto {
    private String name;
    private String ownerLogin;
    private List<BranchDto> branches;

    public RepositoryDto(String name, String ownerLogin, List<BranchDto> branches) {
        this.name = name;
        this.ownerLogin = ownerLogin;
        this.branches = branches;
    }

    public String getName() {
        return name;
    }

    public String getOwnerLogin() {
        return ownerLogin;
    }

    public List<BranchDto> getBranches() {
        return branches;
    }
}