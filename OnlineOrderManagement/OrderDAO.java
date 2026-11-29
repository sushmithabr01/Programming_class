import java.sql.*;
import java.util.*;

public class OrderDAO implements OrderOperations {

    LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
    LinkedList<Order> pendingOrders = new LinkedList<>();

    public void loadOrders() {

        orders.clear();
        pendingOrders.clear();

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM orders ORDER BY order_id");

            while (rs.next()) {

                Order o = new Order(
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("product_name"),
                        rs.getDouble("total_amount"),
                        rs.getString("order_status")
                );

                orders.put(o.orderId, o);

                if (o.orderStatus.equalsIgnoreCase("Pending")) {
                    pendingOrders.add(o);
                }
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayOrders() {

        System.out.println("\nALL ORDERS");

        for (Order o : orders.values()) {
            System.out.println(o);
        }
    }

    public void displayPendingOrders() {

        System.out.println("\nPENDING ORDERS");

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        for (Order o : pendingOrders) {
            System.out.println(o);
        }
    }

    public void processFirstOrder() {

        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders to process");
            return;
        }

        Order o = pendingOrders.removeFirst();

        if (updateStatus(o.orderId)) {

            o.orderStatus = "Processed";
            orders.put(o.orderId, o);

            System.out.println("Order processed successfully");
            System.out.println(o);
        }
        else {
            pendingOrders.addFirst(o);
            System.out.println("Unable to process order");
        }
    }

    public boolean updateStatus(int id) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query =
                    "UPDATE orders SET order_status=? WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "Processed");
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            con.close();

            return result > 0;
        }
        catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public void addOrder(Order o) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query =
                    "INSERT INTO orders(customer_name, product_name, total_amount, order_status) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(
                    query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, o.customerName);
            ps.setString(2, o.productName);
            ps.setDouble(3, o.totalAmount);
            ps.setString(4, "Pending");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                o.orderId = rs.getInt(1);
                o.orderStatus = "Pending";

                orders.put(o.orderId, o);
                pendingOrders.add(o);

                System.out.println("Order added successfully");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteOrder(int id) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM orders WHERE order_id=?");

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                orders.remove(id);
                pendingOrders.removeIf(o -> o.orderId == id);

                System.out.println("Order deleted successfully");
            }
            else {
                System.out.println("Order not found");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}