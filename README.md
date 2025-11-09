# COMP3005 Assignment 3: Student Database Manager

A Java application for managing student records in PostgreSQL.

### Setup Requirements

- **Java JDK 17+**
- **PostgreSQL** installed locally
- **PostgreSQL database server (pgAdmin)** installed and running
- **Maven** (included with IntelliJ or install separately)
- **PostgreSQL JDBC Driver** (version 42.7.8) added as dependency

**Note:** This project is configured for Java 17. If using a different JDK version, update the `maven.compiler.source` and `maven.compiler.target` values in `pom.xml` to match your JDK version.

### Database Setup

1. Clone this repository.
2. In pgAdmin, create a new database called `StudentDatabase`
3. Right-click on the database and open **Query Tool**
4. Click on **Open File** and select: `StudentDatabaseManager/database/database_setup.sql`
5. Run **Execute script** to create and populate the table with the initial records

### Configuration

Before running, update your database credentials in `StudentDatabaseManager.java`:

```java
String url = "jdbc:postgresql://localhost:5432/StudentDatabase";
String user = "your_username";
String password = "your_password";
```

### Running the Application

Compile and run from the project root directory (replace path with your PostgreSQL jar path):

```powershell
javac -cp "C:\Users\navit\.m2\repository\org\postgresql\postgresql\42.7.8\postgresql-42.7.8.jar" src/main/java/StudentDatabaseManager.java

cd src/main/java

java -cp ".;C:\Users\navit\.m2\repository\org\postgresql\postgresql\42.7.8\postgresql-42.7.8.jar" StudentDatabaseManager
```


### Video Demonstration

Link to video demo: https://youtu.be/E-s55CqS7HE