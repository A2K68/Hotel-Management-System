import java.sql.*;

public class Booking {

    // Check if room is already booked before booking
    private boolean isRoomBooked(int roomNo) {
        String sql = "SELECT is_booked FROM room WHERE room_no = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, roomNo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("is_booked");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // assume not booked if error
    }

    public void checkIn(int customerId, int roomNo, String checkInDate, String checkOutDate) {
        if (isRoomBooked(roomNo)) {
            System.out.println("Sorry, Room " + roomNo + " is already booked.");
            return;
        }

        String insertSQL = "INSERT INTO booking (customer_id, room_no, check_in, check_out) VALUES (?, ?, ?, ?)";
        Room room = new Room();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertSQL)) {

            stmt.setInt(1, customerId);
            stmt.setInt(2, roomNo);
            stmt.setDate(3, Date.valueOf(checkInDate));
            stmt.setDate(4, Date.valueOf(checkOutDate));

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                room.allocateRoom(roomNo); // mark room as booked
                System.out.println("Check-in successful for Room " + roomNo);
            } else {
                System.out.println("Failed to check in.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void checkOut(int roomNo) {
        String deleteSQL = "DELETE FROM booking WHERE room_no = ?";
        Room room = new Room();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteSQL)) {

            stmt.setInt(1, roomNo);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                room.freeRoom(roomNo); // free the room
                System.out.println("Check-out successful. Room " + roomNo + " is now available.");
            } else {
                System.out.println("No active booking found for Room " + roomNo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewBookings() {
        String sql = "SELECT b.id, c.name, b.room_no, b.check_in, b.check_out FROM booking b " +
                "JOIN customer c ON b.customer_id = c.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Active Bookings:");
            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                System.out.println("Booking ID: " + rs.getInt("id")
                        + ", Customer: " + rs.getString("name")
                        + ", Room: " + rs.getInt("room_no")
                        + ", Check-in: " + rs.getDate("check_in")
                        + ", Check-out: " + rs.getDate("check_out"));
            }
            if (!hasBookings) {
                System.out.println("No active bookings found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
