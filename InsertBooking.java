import java.sql.*;
public class InsertBooking {
	public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_db",
                "root",
                "Rohanhari123"
            );

            String query = "INSERT INTO bookings (customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);
            ps.setInt(2, 101);
            ps.setDate(3, Date.valueOf("2026-05-01"));
            ps.setDate(4, Date.valueOf("2026-05-05"));

            ps.executeUpdate();

            System.out.println("Booking inserted!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
