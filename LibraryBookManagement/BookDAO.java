import java.sql.*;

public class BookDAO {

    public void retrieveBooks(BookOperations op) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return;

            String query = "SELECT * FROM books";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Book b = new Book(
                    rs.getInt("book_id"),
                    rs.getString("book_name"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("available_copies")
                );

                op.addBook(b);
            }

            System.out.println("Books retrieved successfully");
            con.close();
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public boolean insertBook(Book b) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query = "INSERT INTO books VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, b.bookId);
            ps.setString(2, b.bookName);
            ps.setString(3, b.author);
            ps.setString(4, b.category);
            ps.setInt(5, b.availableCopies);

            int rows = ps.executeUpdate();

            con.close();
            return rows > 0;
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
            return false;
        }
    }

    public boolean updateCopies(int id, int copies) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query = "UPDATE books SET available_copies=? WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, copies);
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

    public boolean deleteBook(int id) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) return false;

            String query = "DELETE FROM books WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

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