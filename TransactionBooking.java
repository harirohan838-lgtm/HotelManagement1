import java.sql.*;
public class TransactionBooking {
	public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_db",
                "root",
                "Rohanhari123"
            );

            con.setAutoCommit(false); // START TRANSACTION

            int customerId = 1;
            int roomId = 101;

            // Step 1: Reduce room availability
            String updateRoom = "UPDATE rooms SET available = available - 1 WHERE room_id = ? AND available > 0";
            PreparedStatement ps1 = con.prepareStatement(updateRoom);
            ps1.setInt(1, roomId);

            int rowsAffected = ps1.executeUpdate();

            if (rowsAffected > 0) {

                // Step 2: Insert booking
                String insertBooking = "INSERT INTO bookings (customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";
                PreparedStatement ps2 = con.prepareStatement(insertBooking);

                ps2.setInt(1, customerId);
                ps2.setInt(2, roomId);
                ps2.setDate(3, Date.valueOf("2026-05-01"));
                ps2.setDate(4, Date.valueOf("2026-05-05"));

                ps2.executeUpdate();

                con.commit(); // SUCCESS
                System.out.println("Booking successful!");

            } else {
                con.rollback(); // FAIL
                System.out.println("No rooms available. Booking failed.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


}
