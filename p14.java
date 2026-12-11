package JavaLabPlan;

import java.sql.*;

public class p14 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    static class StudentRecord {
        int id;
        String name;
        String course;
        double marks;

        StudentRecord(int id, String name, String course, double marks) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + course + " | " + marks;
        }
    }

    public static void main(String[] args) {
        java.util.ArrayList<StudentRecord> students = new java.util.ArrayList<>();

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {

            while (rs.next()) {
                StudentRecord student = new StudentRecord(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks")
                );

                students.add(student);
            }

            System.out.println("Student objects created from database records:");
            for (StudentRecord student : students) {
                System.out.println(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
