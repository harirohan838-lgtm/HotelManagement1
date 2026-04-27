import java.sql.Connection;
import java.sql.DriverManager;
public class Main {
	public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_db",
                "root",
                "Rohanhari123"
            );

            System.out.println("Connected successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
