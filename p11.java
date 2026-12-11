package JavaLabPlan;

import java.sql.*;

public class p11 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             java.util.Scanner sc = new java.util.Scanner(System.in)) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();

            String insertQuery = "INSERT INTO Student VALUES (" + id + ", '"
                    + name.replace("'", "''") + "', '"
                    + course.replace("'", "''") + "', " + marks + ")";

            int inserted = st.executeUpdate(insertQuery);
            System.out.println("Rows inserted: " + inserted);

            int updated = st.executeUpdate(
                    "UPDATE Student SET marks = marks + 1 WHERE id = " + id);
            System.out.println("Rows updated: " + updated);

            ResultSet rs = st.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("course") + " | "
                        + rs.getDouble("marks"));
            }
            rs.close();

            System.out.print("Enter an ID to delete (0 to skip): ");
            int deleteId = sc.nextInt();

            if (deleteId != 0) {
                int deleted = st.executeUpdate(
                        "DELETE FROM Student WHERE id = " + deleteId);
                System.out.println("Rows deleted: " + deleted);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
