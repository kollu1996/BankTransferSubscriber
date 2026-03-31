FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/*.jar app.jar

COPY banking-project-491712-0809d80e5dfd.json credentials.json

EXPOSE 8000

ENTRYPOINT ["java","-jar","/app/app.jar"]