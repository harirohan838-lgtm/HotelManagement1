import java.sql.*;

public class BatchInsert {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_db",
                "root",
                "Rohanhari123"
            );

            Statement stmt = con.createStatement();

            stmt.addBatch("INSERT INTO rooms (room_id, type, price, available) VALUES (105, 'Premium', 5000, 3)");
            stmt.addBatch("INSERT INTO rooms (room_id, type, price, available) VALUES (106, 'Economy', 1200, 10)");

            stmt.executeBatch();

            System.out.println("Batch insert successful!");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
