package revision5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class test3 {
    public static void main(String[] args) {
        // Database URL, username, and password
        String jdbcURL = "jdbc:mysql://localhost:3306/your_database";
        String dbUser = "your_username";
        String dbPassword = "your_password";

        // SQL DELETE query
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try {
            // Load the MySQL JDBC driver (if not using auto-loading via JDBC 4.0+)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish a connection
            Connection connection = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);

            // Create a PreparedStatement
            PreparedStatement statement = connection.prepareStatement(sql);

            // Set the parameters
            statement.setInt(1, 101);

            // Execute the DELETE query
            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("A record was deleted successfully!");
            }

            // Close the statement and connection
            statement.close();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
