package dao;

import database.DatabaseConnection;
import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Add a new book
    public void addBook(Book book) {

        String query = "INSERT INTO books(title, author) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());

            ps.executeUpdate();

            System.out.println("Book added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // View available books
    public List<Book> getAvailableBooks() {

        List<Book> books = new ArrayList<>();

        String query = "SELECT * FROM books WHERE is_available = true";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getBoolean("is_available")
                );

                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }


    // Issue a book
    public void issueBook(int id) {

        String query = "UPDATE books SET is_available = false WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Book issued successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Return a book
    public void returnBook(int id) {

        String query = "UPDATE books SET is_available = true WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Book returned successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}