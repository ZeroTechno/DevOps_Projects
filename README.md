# Task 2: Jenkins Remoting Project

## Overview
Demonstrates distributed build execution using a Jenkins controller (`jenkins/jenkins:lts-jdk17`) and a separate inbound agent container (`jenkins/inbound-agent:jdk17`) over a Docker network (`jenkins-net`), with label-based **node isolation**.

## Architecture & Node Isolation
- **Agent Node:** `remote-agent-1` connected via inbound agent (`-webSocket`) with working directory `/home/jenkins/agent`.
- **Label & Isolation:** Assigned label `remote-worker` and set node usage to *"Only build jobs with label expressions matching this node"* so pipelines route explicitly to the remote agent rather than the built-in controller node.
- **Pipeline Definition:** `Jenkinsfile` uses `agent { label 'remote-worker' }`, prints node identity (`hostname`, `uname -a`, `pwd`), and generates a build artifact inside the agent workspace.

## Cleanup Commands
```bash
docker stop jenkins-remote-agent jenkins-controller
docker rm jenkins-remote-agent jenkins-controller
docker network rm jenkins-net

## Verified Outcome
Confirmed Pipeline execution on remote-agent-1 (separate container hostname and /home/jenkins/agent/workspace/...) and artifact creation before tearing down containers.
