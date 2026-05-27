FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]

# docker build -t myapp:latest .
# docker run -p 8080:8080 myapp:latest

