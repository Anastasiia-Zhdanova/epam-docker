FROM eclipse-temurin:19-jre-alpine

LABEL authors="anastasiia"

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]