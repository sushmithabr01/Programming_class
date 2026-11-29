import java.sql.*;

public class VehicleDAO {

    public void addVehicle(Vehicle v, String type) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO vehicles VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.vehicleId);
            ps.setString(2, v.vehicleName);
            ps.setString(3, type);
            ps.setDouble(4, v.rentPerDay);
            ps.setString(5, v.availability);

            ps.executeUpdate();
            System.out.println("Vehicle added successfully");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewVehicles() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM vehicles");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("vehicleId") + " " +
                    rs.getString("vehicleName") + " " +
                    rs.getString("vehicleType") + " " +
                    rs.getDouble("rentPerDay") + " " +
                    rs.getString("availability")
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchVehicle(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM vehicles WHERE vehicleId=?"
            );

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Vehicle Found: " +
                        rs.getString("vehicleName"));
            } else {
                System.out.println("Vehicle not found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateAvailability(int id, String status) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE vehicles SET availability=? WHERE vehicleId=?"
            );

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Availability updated");
            else
                System.out.println("Vehicle not found");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteVehicle(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM vehicles WHERE vehicleId=?"
            );

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Vehicle deleted");
            else
                System.out.println("Vehicle not found");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public Vehicle getVehicle(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM vehicles WHERE vehicleId=?"
            );

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String type = rs.getString("vehicleType");
                int vehicleId = rs.getInt("vehicleId");
                String name = rs.getString("vehicleName");
                double rent = rs.getDouble("rentPerDay");
                String status = rs.getString("availability");

                con.close();

                switch (type.toLowerCase()) {
                    case "car":
                        return new Car(vehicleId, name, rent, status);
                    case "bike":
                        return new Bike(vehicleId, name, rent, status);
                    case "truck":
                        return new Truck(vehicleId, name, rent, status);
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }
}