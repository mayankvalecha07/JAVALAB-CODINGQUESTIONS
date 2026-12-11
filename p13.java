package JavaLabPlan;

import java.sql.*;

public class p13 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection();
             java.util.Scanner sc = new java.util.Scanner(System.in)) {

            int choice;

            do {
                System.out.println("\\n===== Student Database Menu =====");
                System.out.println("1. Add student");
                System.out.println("2. Display all students");
                System.out.println("3. Search by ID");
                System.out.println("4. Update marks");
                System.out.println("5. Delete student");
                System.out.println("6. Exit");
                System.out.print("Choose an option: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Course: ");
                        String course = sc.nextLine();
                        System.out.print("Marks: ");
                        double marks = sc.nextDouble();

                        try (PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO Student VALUES (?, ?, ?, ?)")) {
                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setString(3, course);
                            ps.setDouble(4, marks);
                            System.out.println("Added rows: " + ps.executeUpdate());
                        }
                        break;

                    case 2:
                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                            while (rs.next()) {
                                System.out.println(rs.getInt("id") + " | "
                                        + rs.getString("name") + " | "
                                        + rs.getString("course") + " | "
                                        + rs.getDouble("marks"));
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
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
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int updateId = sc.nextInt();
                        System.out.print("Enter new marks: ");
                        double newMarks = sc.nextDouble();

                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE Student SET marks = ? WHERE id = ?")) {
                            ps.setDouble(1, newMarks);
                            ps.setInt(2, updateId);
                            System.out.println("Updated rows: " + ps.executeUpdate());
                        }
                        break;

                    case 5:
                        System.out.print("Enter ID to delete: ");
                        int deleteId = sc.nextInt();

                        try (PreparedStatement ps = con.prepareStatement(
                                "DELETE FROM Student WHERE id = ?")) {
                            ps.setInt(1, deleteId);
                            System.out.println("Deleted rows: " + ps.executeUpdate());
                        }
                        break;

                    case 6:
                        System.out.println("Exiting the application.");
                        break;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } while (choice != 6);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
