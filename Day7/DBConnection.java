import java.sql.*;

public class DBConnection {

    public static void main(String[]args) {


        try {
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String username = "root";
            String password = "Admin@123";

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}