# Task 3: Java Application using Gradle

## Overview
A Java 17 application managed with Gradle and JUnit 5, paired with an automated GitHub Actions CI pipeline.

## Build, Test & Run Locally
```bash
gradle clean test
gradle clean build
gradle run
```

## CI/CD Pipeline
Defined in `.github/workflows/gradle-ci.yml` — automatically sets up Temurin JDK 17, resolves dependencies, executes unit tests, and builds artifacts on GitHub Actions.
