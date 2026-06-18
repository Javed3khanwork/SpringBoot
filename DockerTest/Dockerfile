FROM eclipse-temurin:latest
ARG JAR_FILE=/DockerTest/target/*.jar
COPY ${JAR_FILE} /home/app/test_app.jar
ENTRYPOINT ["java","-jar","test_app.jar"]