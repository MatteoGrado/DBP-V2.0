FROM maven:3.9.16-eclipse-temurin-25 AS build

WORKDIR /build
COPY pom.xml ./
COPY src src
RUN --mount=type=cache,target=/root/.m2 \
    for attempt in 1 2 3 4 5; do \
      mvn --batch-mode --no-transfer-progress -U \
        -Dmaven.wagon.http.retryHandler.count=5 \
        -DskipTests package && exit 0; \
      delay=$((attempt * 10)); \
      echo "Maven build failed (attempt ${attempt}/5); retrying in ${delay}s..."; \
      sleep "${delay}"; \
    done; \
    exit 1

FROM eclipse-temurin:25-jre

COPY --from=build /build/target/*.jar /app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]
