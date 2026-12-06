# Task 4: Web Server using Docker

## Overview
Containerizes a static web server using `nginx:alpine`, a custom HTML status page (`html/index.html`), a container `HEALTHCHECK`, and a restart policy (`unless-stopped`).

## Build & Run
```bash
docker build -t codealpha-web:1.0 .
docker run -d --name codealpha-web -p 8080:80 --restart unless-stopped codealpha-web:1.0
```

## Lifecycle, Health & Troubleshooting Commands
- docker ps — Verify running container and 0.0.0.0:8080->80/tcp port mapping
- docker logs codealpha-web — Inspect Nginx startup and HTTP access logs
- docker inspect --format='{{.State.Health.Status}}' codealpha-web — Confirm container health status (healthy)
- docker exec -it codealpha-web nginx -t — Validate Nginx configuration syntax inside the container
- docker stop codealpha-web && docker rm codealpha-web — Stop and remove container after testing

## Verified Outcome
Confirmed Nginx served the custom page on port 8080, passed nginx -t, reported healthy healthcheck status, and cleaned up cleanly with stop and rm.
