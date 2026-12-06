# Task 4: Web Server using Docker

## Overview
Containerizes a static web server using `nginx:alpine`, custom HTML content, a container `HEALTHCHECK`, and a restart policy.

## Build & Run
```bash
docker build -t codealpha-web:1.0 .
docker run -d --name codealpha-web -p 8080:80 --restart unless-stopped codealpha-web:1.0
```

## Lifecycle & Troubleshooting Commands
- `docker ps` — Check running containers and port mappings
- `docker logs codealpha-web` — Inspect Nginx access/error logs
- `docker inspect --format='{{.State.Health.Status}}' codealpha-web` — Check health status
- `docker exec -it codealpha-web nginx -t` — Test Nginx configuration inside the container
- `docker stop codealpha-web && docker rm codealpha-web` — Stop and remove container
