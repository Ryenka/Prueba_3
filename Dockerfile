# Etapa 1: Compilación con Maven y JDK 21
FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

# Copiar pom.xml primero para aprovechar la caché de dependencias de Docker
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar código fuente y compilar el .jar (omitimos tests para agilizar el build)
COPY src ./src
RUN mvn clean package -DskipTests -B

# Etapa 2: Imagen final ligera con JRE 21
FROM eclipse-temurin:21-jre

WORKDIR /app

# Crear usuario no root 'plumbus'
RUN groupadd --system plumbus && useradd --system --gid plumbus --no-create-home plumbus

# Copiar el .jar compilado desde la etapa de construcción asignando permisos a plumbus
COPY --from=builder --chown=plumbus:plumbus /build/target/*.jar app.jar

# Variables de entorno y puerto expuesto
ENV APP_ENV=production
EXPOSE 3001

# Ejecutar la aplicación con el usuario no root
USER plumbus

ENTRYPOINT ["java", "-jar", "app.jar"]
