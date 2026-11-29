package util;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/academicdb";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected !!!!!!");
            return con;
        }
        catch (Exception e) {
            System.out.println("error !!!!!!" + e);
            return null;
        }
    }
}