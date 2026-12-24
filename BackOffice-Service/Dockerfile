FROM maven:3.9.16-eclipse-temurin-25 AS build

WORKDIR /build
COPY pom.xml ./
COPY src src
RUN --mount=type=cache,target=/root/.m2 \
    mvn --batch-mode --no-transfer-progress -DskipTests package

FROM eclipse-temurin:25-jre

COPY --from=build /build/target/*.jar /app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]
