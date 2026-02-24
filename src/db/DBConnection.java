package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // CHANGE PASSWORD if needed
    private static final String URL =
            "jdbc:postgresql://localhost:5432/promanage_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "golu123";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ DATABASE CONNECTED SUCCESSFULLY");

            return con;

        } catch (ClassNotFoundException e) {
            System.out.println("❌ PostgreSQL Driver not found!");
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
        return null;
    }
}