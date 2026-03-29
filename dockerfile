FROM eclipse-temurin:17-jdk-alpine
COPY main-app/target/uyen.jar /uyen.jar
ENTRYPOINT ["java","-jar","/uyen.jar"]
EXPOSE 8080