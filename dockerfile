FROM openjdk:21-jdk-slim
COPY build/libs/PrimerProyectoJava-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]