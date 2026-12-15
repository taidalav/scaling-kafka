# Docker build and run
docker-compose up -d

# Wait for services to be ready
sleep 10

# Build the application
./gradlew clean build

# Run the application
./gradlew bootRun
