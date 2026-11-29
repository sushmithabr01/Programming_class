import java.sql.*;

public class EmployeeDAO {

    public void retrieveEmployees(SalaryOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM employees";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );

                op.addSalary(e.employeeId, e.salary);
            }

            System.out.println("Employees retrieved successfully");

            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public boolean updateSalary(int id, double salary) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query = "UPDATE employees SET salary=? WHERE employee_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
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

    public void displayAggregate() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT MAX(salary), MIN(salary), AVG(salary) FROM employees";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                System.out.println("MySQL Highest Salary: " + rs.getDouble(1));
                System.out.println("MySQL Lowest Salary: " + rs.getDouble(2));
                System.out.println("MySQL Average Salary: " + rs.getDouble(3));
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}