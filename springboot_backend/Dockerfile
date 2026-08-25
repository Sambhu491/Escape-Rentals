# Stage 1: Build the app using the heavy JDK
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# Stage 2: Run the app using a tiny, lightweight JRE
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy ONLY the final compiled jar from the build stage
COPY --from=build /app/target/*.jar app.jar

# Render default web service port
EXPOSE 10000

# Explicitly run the exact jar file name we assigned above
CMD ["java", "-jar", "app.jar"]
