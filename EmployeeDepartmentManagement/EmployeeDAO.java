import java.sql.*;

public class EmployeeDAO {

    public void retrieveEmployees(EmployeeOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employees";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                op.addEmployee(e);
            }

            System.out.println("Employees loaded into HashMap");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateSalary(int id, double salary) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary=? WHERE employee_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Database salary updated");
            } else {
                System.out.println("Employee not found in database");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insertEmployee(Employee e) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employees VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.employeeId);
            ps.setString(2, e.employeeName);
            ps.setString(3, e.department);
            ps.setDouble(4, e.salary);

            ps.executeUpdate();

            System.out.println("Employee inserted into database");

            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}