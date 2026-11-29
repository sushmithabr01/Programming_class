import java.sql.*;

public class CustomerDAO {

    public void retrieveCustomers(CustomerOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customers");

            while (rs.next()) {
                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                op.addCustomer(c);
            }

            System.out.println("Customers loaded successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertCustomer(Customer c) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customers VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.customerId);
            ps.setString(2, c.customerName);
            ps.setString(3, c.phoneNumber);
            ps.setString(4, c.city);

            ps.executeUpdate();

            System.out.println("Customer inserted successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public boolean updatePhone(int id, String phone) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE customers SET phone_number=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;

        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }
}