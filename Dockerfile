# ── STAGE 1: BUILD ────────────────────────────────────────────
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app

# Copia o pom.xml e instala o Maven para baixar as dependências
COPY pom.xml .
RUN apk add --no-cache maven && \
    mvn dependency:go-offline -B

# Copia o código-fonte e gera o .jar
COPY src ./src
RUN mvn package -DskipTests -B

# ── STAGE 2: RUNTIME ──────────────────────────────────────────
FROM eclipse-temurin:17-jre-alpine AS runtime

# Segurança: cria usuário não-root
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR /app

# Copia o executável do stage anterior
COPY --from=builder /app/target/*.jar app.jar

USER appuser
EXPOSE 8080

ENTRYPOINT ["java", \
    "-XX:+UseContainerSupport", \
    "-XX:MaxRAMPercentage=75.0", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-jar", "app.jar"]