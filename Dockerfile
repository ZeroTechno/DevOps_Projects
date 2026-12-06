FROM nginx:alpine

# Copy custom static web page into Nginx document root
COPY html/index.html /usr/share/nginx/html/index.html

# Expose default HTTP port
EXPOSE 80

# Verify the web server responds locally inside the container
HEALTHCHECK --interval=30s --timeout=5s --start-period=5s --retries=3 \
  CMD wget -qO- http://localhost:80/ > /dev/null || exit 1
