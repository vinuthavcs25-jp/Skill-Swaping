# Build the Spring Boot application with Java 17.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -B -DskipTests package

# Small Java 17 runtime image.
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/skillswap-1.0.0.jar app.jar
EXPOSE 8080

# Wait for the private MySQL service before starting Spring Boot.
# Fail clearly instead of starting with an unreachable/empty DB host.
ENTRYPOINT ["bash", "-c", "set -eu; if [ -z \"${DB_HOST:-}\" ]; then echo 'ERROR: DB_HOST is not set. Check Render Blueprint environment variables.'; exit 1; fi; DB_PORT=${DB_PORT:-3306}; echo \"Waiting for MySQL at ${DB_HOST}:${DB_PORT}...\"; ready=0; for i in $(seq 1 120); do if (echo > /dev/tcp/${DB_HOST}/${DB_PORT}) >/dev/null 2>&1; then ready=1; break; fi; echo \"MySQL is not reachable yet (${i}/120); retrying in 5 seconds...\"; sleep 5; done; if [ \"$ready\" -ne 1 ]; then echo \"ERROR: MySQL did not become reachable at ${DB_HOST}:${DB_PORT} after 10 minutes.\"; exit 1; fi; echo 'MySQL TCP port is reachable. Starting SkillSwap...'; exec java -jar /app/app.jar"]
