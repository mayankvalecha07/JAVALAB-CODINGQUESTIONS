package JavaLabPlan;

import java.sql.*;

public class p10 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        String createTable = "CREATE TABLE IF NOT EXISTS Student ("
                + "id INT PRIMARY KEY, name VARCHAR(100), "
                + "course VARCHAR(100), marks DOUBLE)";

        try (Connection con = getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(createTable);

            st.executeUpdate("INSERT INTO Student VALUES "
                    + "(1, 'Aman', 'CSE', 85.5) "
                    + "ON DUPLICATE KEY UPDATE marks = 85.5");

            ResultSet rs = st.executeQuery("SELECT * FROM Student");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Marks: " + rs.getDouble("marks"));
                System.out.println("--------------------");
            }

            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
