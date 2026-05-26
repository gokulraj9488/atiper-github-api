# GitHub API Client - Atiper Recruitment Task

## Overview
A Spring Boot REST API that lists GitHub repositories for a given user, excluding forks, with branch information.

## Tech Stack
- Java 25
- Spring Boot 4
- Gradle with Kotlin DSL
- WireMock for testing

## Prerequisites
- Java 25 or higher
- Gradle (included with the project)

## Build

```bash
./gradlew build
```

## Run

```bash
./gradlew bootRun
```

The application starts on `http://localhost:8080`

## API Endpoint

### Get Repositories for a User