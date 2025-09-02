# Spring-Basic_CRUD-App
Simple Crud App using H2-console


🚀 How to Run This Spring Boot CRUD Application

This is a basic Spring Boot CRUD application using the H2 in-memory database.

🛠️ Prerequisites

Make sure you have the following installed:

Java JDK 17+
 (or compatible version)

Maven
 (usually comes with Spring Boot projects)

Git

📥 Clone the Repository
git clone https://github.com/your-username/your-repo-name.git
cd your-repo-name

▶️ Run the Application

You can run the app using:

Option 1: Maven
./mvnw spring-boot:run

Option 2: Java

If you've already built the JAR:

./mvnw clean package
java -jar target/your-app-name-0.0.1-SNAPSHOT.jar


Replace your-app-name-0.0.1-SNAPSHOT.jar with the actual name of the built JAR file.

🌐 Access the Application

Once the app is running, open your browser and go to:

API Base URL: http://localhost:8080

H2 Console: http://localhost:8080/h2-console

H2 Console JDBC URL: jdbc:h2:mem:testdb

Make sure to use the following credentials:

Username: sa

Password: (leave blank)