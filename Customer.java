import java.sql.*;

public class Customer {
    public void addCustomer(String name, String phone, String email) {
        String sql = "INSERT INTO customer (name, phone, email) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, phone);
            stmt.setString(3, email);

            stmt.executeUpdate();
            System.out.println("Customer added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewCustomers() {
        String sql = "SELECT * FROM customer";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + ", Name: " + rs.getString("name")
                        + ", Phone: " + rs.getString("phone")
                        + ", Email: " + rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
