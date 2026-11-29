import java.sql.*;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/productdb";
        String username = "root";
        String password = "Admin@123";

        return DriverManager.getConnection(url, username, password);
    }
}