package com.atiper.github;

import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Component
public class GitHubClient {
    private static final String GITHUB_API_URL = "https://api.github.com";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public GitHubClient() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public List<RepositoryDto> getRepositories(String username) {
        try {
            String url = GITHUB_API_URL + "/users/" + username + "/repos";
            String response = restTemplate.getForObject(url, String.class);
            
            if (response == null || response.isEmpty()) {
                throw new UserNotFoundException("User not found");
            }

            JsonNode repos = objectMapper.readTree(response);

            List<RepositoryDto> result = new ArrayList<>();

            for (JsonNode repo : repos) {
                // Skip forks
                if (repo.get("fork").asBoolean()) {
                    continue;
                }

                String repoName = repo.get("name").asText();
                String ownerLogin = repo.get("owner").get("login").asText();

                List<BranchDto> branches = getBranches(username, repoName);

                result.add(new RepositoryDto(repoName, ownerLogin, branches));
            }

            return result;

        } catch (HttpClientErrorException.NotFound e) {
            throw new UserNotFoundException("User not found");
        } catch (UserNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error fetching repositories: " + e.getMessage());
        }
    }

    private List<BranchDto> getBranches(String owner, String repo) {
        try {
            String url = GITHUB_API_URL + "/repos/" + owner + "/" + repo + "/branches";
            String response = restTemplate.getForObject(url, String.class);
            JsonNode branches = objectMapper.readTree(response);

            List<BranchDto> result = new ArrayList<>();

            for (JsonNode branch : branches) {
                String branchName = branch.get("name").asText();
                String sha = branch.get("commit").get("sha").asText();
                result.add(new BranchDto(branchName, sha));
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException("Error fetching branches: " + e.getMessage());
        }
    }
}