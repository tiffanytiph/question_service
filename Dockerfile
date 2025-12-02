FROM eclipse-temurin:21-jre
COPY target/question_service-0.0.1-SNAPSHOT.jar question_service.jar
ENTRYPOINT ["java", "-jar", "question_service.jar"]
