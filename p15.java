package JavaLabPlan;

import java.sql.*;

public class p15 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {

            ResultSetMetaData resultInfo = rs.getMetaData();

            System.out.println("Number of columns: " + resultInfo.getColumnCount());

            for (int i = 1; i <= resultInfo.getColumnCount(); i++) {
                System.out.println("Column name: " + resultInfo.getColumnName(i));
                System.out.println("Data type: " + resultInfo.getColumnTypeName(i));
                System.out.println("Table name: " + resultInfo.getTableName(i));
                System.out.println();
            }

            DatabaseMetaData databaseInfo = con.getMetaData();

            System.out.println("Database: " + databaseInfo.getDatabaseProductName());
            System.out.println("Database version: " + databaseInfo.getDatabaseProductVersion());
            System.out.println("JDBC driver: " + databaseInfo.getDriverName());
            System.out.println("Driver version: " + databaseInfo.getDriverVersion());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
