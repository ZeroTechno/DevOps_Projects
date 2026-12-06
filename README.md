# Task 3: Java Application using Gradle

## Overview
A Java 17 application managed with Gradle and JUnit 5, paired with an automated GitHub Actions CI pipeline (`.github/workflows/gradle-ci.yml`).

## Build, Test & Run Locally
```bash
gradle test
gradle build
gradle run

## CI/CD Pipeline
Configured in .github/workflows/gradle-ci.yml to trigger on pushes and pull requests using:
- actions/checkout@v6
- actions/setup-java@v5 (JDK 17, Temurin)
- gradle/actions/setup-gradle@v6
- gradle clean build (compiles source, executes JUnit unit tests, and packages build artifacts)

## Verified Outcome
Verified automated build and unit test execution on GitHub Actions with current action versions.
