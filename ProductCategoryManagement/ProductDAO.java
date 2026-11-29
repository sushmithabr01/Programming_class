import java.sql.*;

public class ProductDAO {

    public void retrieveProducts(CategoryOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price")
                );

                op.categories.add(p.category);
            }

            System.out.println("Products retrieved successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertProduct(Product p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.productId);
            ps.setString(2, p.productName);
            ps.setString(3, p.category);
            ps.setDouble(4, p.price);

            ps.executeUpdate();

            System.out.println("Product inserted successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}