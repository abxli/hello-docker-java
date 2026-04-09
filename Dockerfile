FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy source code
COPY src/main/java /app

# Compile
RUN javac app/HelloApp.java

# Run (IMPORTANT: include classpath)
CMD ["java", "-cp", ".", "app.HelloApp"]