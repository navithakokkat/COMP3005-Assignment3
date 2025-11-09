import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.Date;

public class StudentDatabaseManager {
    public static void main(String[] args) {
        // Parameters for database connection
        String url = "jdbc:postgresql://localhost:5432/StudentDatabase";
        String user = "postgres";
        String password = "postgres";

        try {
            // Connect to database
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            if(connection != null){
                System.out.println("Connected to the database \n");

                // Call functions to demonstrate CRUD operations
                getAllStudents(connection);

                addStudent(connection, "Navitha", "Kokkat", "navitha.kokkat@example.com", Date.valueOf("2025-09-03"));
                // Show updated list
                getAllStudents(connection);

                updateStudentEmail(connection, 4, "new_email@example.com");
                // Show updated list
                getAllStudents(connection);

                deleteStudent(connection, 4);
                // Show updated list
                getAllStudents(connection);

                // Close connection
                connection.close();
            } else {
                System.out.println("Failed to connect to the database");
            }
        } catch (Exception e){
            System.out.println(e);
        }
    }

    // Retrieve and display all records from the students table
    public static void getAllStudents(Connection connection) {
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM students");

            // Display headers of columns
            System.out.printf("%-12s %-15s %-15s %-30s %-15s%n",
                "Student ID", "First Name", "Last Name", "Email", "Enrollment Date");
            System.out.println("--------------------------------------------------------------------------------------------");

            // Display each student record
            while (resultSet.next()) {
                int studentId = resultSet.getInt("student_id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String email = resultSet.getString("email");
                Date enrollmentDate = resultSet.getDate("enrollment_date");

                System.out.printf("%-12d %-15s %-15s %-30s %-15s%n", studentId, firstName, lastName, email, enrollmentDate);
            }
            System.out.println();

            resultSet.close();
            statement.close();
        } catch (Exception e) {
            System.out.println(e + "\n");
        }

    }

    // Insert a new student record into the students table
    public static void addStudent(Connection connection, String first_name, String last_name, String email, Date enrollment_date) {
        try {
            // Set given student attributes as parameters for query
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)");
            preparedStatement.setString(1, first_name);
            preparedStatement.setString(2, last_name);
            preparedStatement.setString(3, email);
            preparedStatement.setDate(4, enrollment_date);

            // Execute SQL Query to add student
            int rowsInserted = preparedStatement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Student added successfully: " + first_name + " " + last_name + "\n");
            }

            preparedStatement.close();
        } catch (Exception e) {
            System.out.println(e + "\n");
        }
    }

    // Update the email address for a student with the specified student_id
    public static void updateStudentEmail(Connection connection, int student_id, String new_email) {
        try {
            // Set given student attributes as parameters for query
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE students SET email = ? WHERE student_id = ?");
            preparedStatement.setString(1, new_email);
            preparedStatement.setInt(2, student_id);

            // Execute SQL Query to update the student email
            int rowsUpdated = preparedStatement.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Email updated successfully for student ID: " + student_id + "\n");
            } else {
                System.out.println("No student found with ID: " + student_id + "\n");
            }

            preparedStatement.close();
        } catch (Exception e) {
            System.out.println(e  + "\n");
        }
    }

    // Delete the record of the student with the specified student_id
    public static void deleteStudent(Connection connection, int student_id) {
        try {
            // Set given student ID as parameter for query
            PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM students WHERE student_id = ?");
            preparedStatement.setInt(1, student_id);

            // Execute SQL Query to delete student
            int rowsDeleted = preparedStatement.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Student deleted successfully with ID: " + student_id + "\n");
            } else {
                System.out.println("No student found with ID: " + student_id + "\n");
            }

            preparedStatement.close();
        } catch (Exception e) {
            System.out.println(e + "\n");
        }
    }

}
