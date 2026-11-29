import java.sql.*;

public class ProductDAO {

    public void retrieveProducts(ProductOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM products";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity")
                );

                op.addProduct(p);
            }

            System.out.println("Products retrieved successfully");
            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public boolean updatePrice(int id, double price) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query = "UPDATE products SET price=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        }
    }
}