FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

RUN addgroup --system dossiermedical && adduser --system --ingroup dossiermedical dossiermedical

COPY --from=builder /app/target/dossiermedical-service-*.jar app.jar

RUN chown -R dossiermedical:dossiermedical /app

USER dossiermedical

EXPOSE 8084

HEALTHCHECK --interval=30s --timeout=3s --start-period=90s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8084/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
