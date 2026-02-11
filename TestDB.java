import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "Harshini#2209"
            );
            System.out.println("✅ Connected to database successfully!");
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}