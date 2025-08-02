package data;

import java.sql.*;

public class DatabaseHelper {

    private static final String URL = "jdbc:sqlite:library.db";

    // Get a reusable connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Initialize database and create tables
    public static void initializeDatabase() {
        String createBooksTable = """
            CREATE TABLE IF NOT EXISTS books (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                author TEXT NOT NULL,
                isbn TEXT NOT NULL,
                isBorrowed INTEGER DEFAULT 0
            );
            """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createBooksTable);
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("Database initialization error: " + e.getMessage());
        }
    }


    // Insert a book
    public static void insertBook(String title, String author, String isbn) {
        String sql = "INSERT INTO books(title, author, isbn, isBorrowed) VALUES(?, ?, ?, 0)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);

            pstmt.executeUpdate();
            System.out.println("Book inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Error inserting book: " + e.getMessage());
        }
    }
}
