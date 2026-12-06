# CodeAlpha DevOps Internship Tasks

Completed DevOps internship tasks organized with **one branch per project** for clean inspection and submission. All tasks were built and verified using free, local/open-source tooling and GitHub Actions without paid cloud bills.

## Project Branches

- **`task-4-docker-web-server`** — Web Server using Docker (`nginx:alpine`, custom HTML page, `HEALTHCHECK`, container lifecycle & troubleshooting)
  - Direct link: `https://github.com/ZeroTechno/codealpha_tasks/tree/task-4-docker-web-server`
- **`task-3-gradle-java-app`** — Java Application using Gradle & GitHub Actions CI (Gradle build & JUnit 5 tests automated on push)
  - Direct link: `https://github.com/ZeroTechno/codealpha_tasks/tree/task-3-gradle-java-app`
- **`task-2-jenkins-remoting`** — Jenkins Remoting Project (Jenkins controller + isolated inbound agent node with `remote-worker` label and `Jenkinsfile` pipeline)
  - Direct link: `https://github.com/ZeroTechno/codealpha_tasks/tree/task-2-jenkins-remoting`

## Verification Summary
- **Task 4:** Built image, ran detached container on port `8080`, verified `healthy` state and `nginx -t`, and cleaned up container after testing.
- **Task 3:** Configured Gradle build + JUnit test and automated CI via GitHub Actions (`actions/checkout@v6`, `actions/setup-java@v5`, `gradle/actions/setup-gradle@v6`).
- **Task 2:** Connected `remote-agent-1` (`remote-worker` label, restricted to matching label expressions) and ran a Pipeline job executing directly on the remote agent container.
