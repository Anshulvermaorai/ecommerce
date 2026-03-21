# ====== Build Stage (Compiles your code) ======
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy the pom.xml and source code to the cloud server
COPY pom.xml .
COPY src ./src

# Tell Maven to build the .jar file right now
RUN mvn clean package -DskipTests

# ====== Run Stage (Runs your server) ======
FROM eclipse-temurin:17-jre
WORKDIR /app

# Copy the newly built .jar file from the Build Stage
COPY --from=build /app/target/*.jar app.jar

# Expose the port
EXPOSE 8080

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]