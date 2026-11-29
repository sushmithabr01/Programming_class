import java.sql.*;

public class StudentDAO {

    public void retrieveStudents(NameOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department")
                );

                op.names.add(s.studentName);
            }

            System.out.println("Students retrieved successfully");

            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public void insertStudent(Student s) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "INSERT INTO students VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.studentId);
            ps.setString(2, s.studentName);
            ps.setString(3, s.department);

            ps.executeUpdate();

            System.out.println("Student inserted successfully");

            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}