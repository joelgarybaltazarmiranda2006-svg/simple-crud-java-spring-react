FROM eclipse-temurin:8-jdk AS build
WORKDIR /app

COPY gradlew build.gradle settings.gradle ./
COPY gradle ./gradle
RUN sh gradlew --no-daemon dependencies > /dev/null 2>&1 || true

COPY src ./src
RUN sh gradlew --no-daemon clean bootJar -x test

FROM eclipse-temurin:8-jre-alpine
WORKDIR /app
RUN addgroup -S spring && adduser -S spring -G spring
COPY --from=build /app/build/libs/*.jar app.jar
USER spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]