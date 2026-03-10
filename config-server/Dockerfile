# Etapa 1: Build-8-33.56
FROM eclipse-temurin:17-alpine3.22  AS build
WORKDIR /app

RUN apk add --no-cache maven

COPY . .

RUN mvn clean package -DskipTests -pl config-server -am

# Etapa 2: Runtime (Imagen final optimizada)
FROM eclipse-temurin:17-jre-alpine3.22 
RUN apk add --no-cache curl bash
WORKDIR /app

COPY --from=build /app/config-server/target/*.jar app.jar

EXPOSE 8888

ENTRYPOINT ["java", "-jar", "app.jar"]