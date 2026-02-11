import java.sql.*;
import java.util.*;

public class LibraryManagementSystem {

    // 🔹 Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";          // Your MySQL username
    private static final String PASSWORD = "Harshini#2209";  // Your MySQL password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to database successfully!");

            do {
                System.out.println("\n📚 Library Management System (DB Version)");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Search Book");
                System.out.println("4. Delete Book");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> addBook(conn, sc);
                    case 2 -> viewBooks(conn);
                    case 3 -> searchBook(conn, sc);
                    case 4 -> deleteBook(conn, sc);
                    case 5 -> System.out.println("Exiting... ✅");
                    default -> System.out.println("Invalid choice! Try again.");
                }
            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }

        sc.close();
    }

    // Add a book
    private static void addBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        String sql = "INSERT INTO books (title, author, isbn) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);
            pstmt.executeUpdate();
            System.out.println("✅ Book added successfully!");
        }
    }

    // View all books
    private static void viewBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            boolean found = false;
            System.out.println("\nList of Books:");
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + ". " +
                        rs.getString("title") + " | " +
                        rs.getString("author") + " | ISBN: " +
                        rs.getString("isbn")
                );
            }
            if (!found) System.out.println("No books found.");
        }
    }

    // Search a book by title
    private static void searchBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();

        String sql = "SELECT * FROM books WHERE title LIKE ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + title + "%");
            ResultSet rs = pstmt.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + ". " +
                        rs.getString("title") + " | " +
                        rs.getString("author") + " | ISBN: " +
                        rs.getString("isbn")
                );
            }
            if (!found) System.out.println("No matching books found.");
        }
    }

    // Delete a book by ID
    private static void deleteBook(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter book ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM books WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Book deleted successfully!");
            else System.out.println("Book not found!");
        }
    }
}
