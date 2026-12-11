package JavaLabPlan;

import java.sql.*;

public class p16 {
    static final String URL = "jdbc:mysql://localhost:3306/javalab";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement debit = con.prepareStatement(
                    "UPDATE Account SET balance = balance - ? WHERE id = ?");
                 PreparedStatement credit = con.prepareStatement(
                    "UPDATE Account SET balance = balance + ? WHERE id = ?")) {

                double amount = 500.0;

                debit.setDouble(1, amount);
                debit.setInt(2, 1);

                if (debit.executeUpdate() != 1) {
                    throw new SQLException("Source account was not found.");
                }

                credit.setDouble(1, amount);
                credit.setInt(2, 2);

                if (credit.executeUpdate() != 1) {
                    throw new SQLException("Destination account was not found.");
                }

                con.commit();
                System.out.println("Money transferred successfully.");

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Something went wrong. Transaction rolled back.");
                System.out.println("SQL state: " + e.getSQLState());
                System.out.println("Error code: " + e.getErrorCode());
                System.out.println("Message: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
