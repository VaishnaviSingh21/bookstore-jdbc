package org.example;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

    public void addBook(book Book) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO Book(title, author, price) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, Book.getTitle());
            ps.setString(2, Book.getAuthor());
            ps.setDouble(3, Book.getPrice());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAllBooks() {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM BOOK";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getDouble("price") + " | "
                );

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void SearchBook(String title) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM BOOK WHERE title=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getDouble("price") + " | "
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
