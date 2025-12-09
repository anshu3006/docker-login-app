# Use official JDK image
FROM eclipse-temurin:21-jdk 

# Create a working directory
WORKDIR /app

# Copy Java source file into container
COPY LoginApp.java /app

# Compile the Java source file
RUN javac LoginApp.java

# Command to run the program
CMD ["java", "LoginApp"]