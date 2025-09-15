import java.sql.*;

public class LoginService {
    private final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private final String USER = "root"; // change if your MySQL username is different
    private final String PASS = "shannidha";     // change if your MySQL password is set

    // Sign up staff
    public void signUpStaff(String username, String password) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, 'staff')";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.executeUpdate();
            System.out.println("Staff account created successfully!");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: Username already exists.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Login method
    public String login(String username, String password) {
        String sql = "SELECT role FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // invalid login
    }

    // Get customer ID for a username
    public Integer getCustomerId(String username) {
        String sql = "SELECT customer_id FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("customer_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
