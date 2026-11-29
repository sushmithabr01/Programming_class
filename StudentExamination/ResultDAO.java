import java.sql.*;

public class ResultDAO implements ResultOperations {

    public void insertResult(StudentResult s) {

        String sql = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getResultId());
            ps.setInt(2, s.getStudentId());
            ps.setString(3, s.getStudentName());
            ps.setString(4, s.getSubject());
            ps.setInt(5, s.getMarks());
            ps.setString(6, s.getResult());

            ps.executeUpdate();
            System.out.println("Result inserted successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void retrieveResult(int studentId) {

        String sql = "SELECT * FROM exam_results WHERE studentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("\nResult ID: " + rs.getInt("resultId"));
                    System.out.println("Student ID: " + rs.getInt("studentId"));
                    System.out.println("Name: " + rs.getString("studentName"));
                    System.out.println("Subject: " + rs.getString("subject"));
                    System.out.println("Marks: " + rs.getInt("marks"));
                    System.out.println("Result: " + rs.getString("result"));
                }

                if (!found) {
                    System.out.println("Student result not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateMarks(int resultId, int marks) {

        String sql = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";

        String status = marks >= 35 ? "Pass" : "Fail";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, marks);
            ps.setString(2, status);
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Marks updated successfully!");
            else
                System.out.println("Result ID not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteResult(int resultId) {

        String sql = "DELETE FROM exam_results WHERE resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Result deleted successfully!");
            else
                System.out.println("Result ID not found!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayAbove80() {

        String sql = "SELECT * FROM exam_results WHERE marks > 80";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== STUDENTS ABOVE 80 MARKS =====");

            while (rs.next()) {
                System.out.println(
                    rs.getString("studentName") + " - " +
                    rs.getString("subject") + " - " +
                    rs.getInt("marks")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void calculateAverage() {

        String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Average Marks: " +
                                   rs.getDouble("averageMarks"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayHighestMarks() {

        String sql = "SELECT MAX(marks) AS highestMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("Highest Marks: " +
                                   rs.getInt("highestMarks"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}