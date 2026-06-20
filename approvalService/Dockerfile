# ----- FROM -------------------------------------------------
# используем лёгкий JDK‑образ
FROM eclipse-temurin:17-jdk-alpine

# ----- METADATA ----------------------------------------------
LABEL maintainer="you@example.com"
LABEL description="EasyUM microservice"

# ----- WORKDIR ------------------------------------------------
WORKDIR /app

# ----- COPY JAR ------------------------------------------------
# Gradle собирает jar в build/libs/<module>-1.0-SNAPSHOT.jar
COPY build/libs/approvalService-1.0-SNAPSHOT.jar app.jar

# ----- EXPOSE -------------------------------------------------
# Порт, который слушает Spring Boot (по умолчанию 8080)
EXPOSE 8080

# ----- ENTRYPOINT ---------------------------------------------
ENTRYPOINT ["java","-jar","/app/app.jar"]