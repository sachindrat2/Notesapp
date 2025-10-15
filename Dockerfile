FROM nginx:alpine

# Set working directory
WORKDIR /usr/share/nginx/html

# Remove default Nginx files
RUN rm -rf ./*

# Create the subfolder that index.html expects
RUN mkdir Maguchilogistic

# Copy build output into that subfolder
COPY composeApp/build/distributions/ ./Maguchilogistic/

# Expose port 80
EXPOSE 80

# Start Nginx
CMD ["nginx", "-g", "daemon off;"]
