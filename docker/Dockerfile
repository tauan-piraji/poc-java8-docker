# Etapa 1: Build da aplicação
FROM maven:3.8.4-openjdk-8 AS builder

# Define o diretório de trabalho
WORKDIR /app

# Copia o POM e baixa as dependências (cache eficiente)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copia o código fonte
COPY src ./src

# Compila e empacota a aplicação
RUN mvn clean package -DskipTests

# Etapa 2: Imagem final leve
FROM openjdk:8-jre-alpine

# Instala dependências opcionais (para troubleshooting)
RUN apk add --no-cache curl

# Diretório da aplicação
WORKDIR /app

# Copia o JAR do estágio de build
COPY --from=builder /app/target/*.jar app.jar

# Cria um usuário não-root para segurança
RUN addgroup -S spring && adduser -S spring -G spring
USER spring

# Porta exposta
EXPOSE 8082

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD curl -f http://localhost:8082/postgres-java-angular/actuator/health || exit 1

# Comando de inicialização
ENTRYPOINT ["java", "-jar", "app.jar"]