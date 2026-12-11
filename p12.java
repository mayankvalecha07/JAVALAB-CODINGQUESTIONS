package JavaLabPlan;

import java.sql.*;

public class p12 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection();
             java.util.Scanner sc = new java.util.Scanner(System.in)) {

            String insertQuery = "INSERT INTO Student VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
                ps.setInt(1, 101);
                ps.setString(2, "Riya");
                ps.setString(3, "AI/ML");
                ps.setDouble(4, 91.5);

                System.out.println("Rows inserted: " + ps.executeUpdate());
            }

            System.out.print("Enter ID to search: ");
            int searchId = sc.nextInt();

            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM Student WHERE id = ?")) {
                ps.setInt(1, searchId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println(rs.getInt("id") + " | "
                                + rs.getString("name") + " | "
                                + rs.getString("course") + " | "
                                + rs.getDouble("marks"));
                    } else {
                        System.out.println("Student not found.");
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE Student SET marks = ? WHERE id = ?")) {
                ps.setDouble(1, 95.0);
                ps.setInt(2, 101);
                System.out.println("Rows updated: " + ps.executeUpdate());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
