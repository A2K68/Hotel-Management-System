import java.sql.*;

public class Room {

    public void addRoom(int roomNo, String type, double price) {
        String sql = "INSERT INTO room (room_no, type, price) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roomNo);
            stmt.setString(2, type);
            stmt.setDouble(3, price);

            stmt.executeUpdate();
            System.out.println("Room added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewRooms() {
        String sql = "SELECT * FROM room";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Room List:");
            while (rs.next()) {
                System.out.println("Room No: " + rs.getInt("room_no")
                        + ", Type: " + rs.getString("type")
                        + ", Price: " + rs.getDouble("price")
                        + ", Booked: " + rs.getBoolean("is_booked"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void allocateRoom(int roomNo) {
        String sql = "UPDATE room SET is_booked = TRUE WHERE room_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roomNo);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Room " + roomNo + " allocated.");
            } else {
                System.out.println("Room not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void freeRoom(int roomNo) {
        String sql = "UPDATE room SET is_booked = FALSE WHERE room_no = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roomNo);
            stmt.executeUpdate();
            System.out.println("Room " + roomNo + " is now available.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
