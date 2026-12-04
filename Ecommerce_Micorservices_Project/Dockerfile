FROM maven:3.9-eclipse-temurin-17 AS build
ARG MODULE
WORKDIR /workspace
COPY . .
RUN test -n "$MODULE" && mvn --batch-mode --no-transfer-progress \
      -pl "$MODULE" -am -DskipTests package && \
    cp "$MODULE"/target/*.jar /application.jar

FROM eclipse-temurin:17-jre-alpine
RUN apk add --no-cache curl && addgroup -S spring && adduser -S -G spring spring
WORKDIR /app
COPY --from=build --chown=spring:spring /application.jar ./application.jar
USER spring
ENTRYPOINT ["java", "-jar", "/app/application.jar"]
