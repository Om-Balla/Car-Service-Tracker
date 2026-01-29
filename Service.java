import java.sql.*;
import java.util.Scanner;

public class Service {

    public static void bookService() {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Vehicle ID: ");
            int vehicleId = sc.nextInt();
            sc.nextLine();

            System.out.print("Service Type: ");
            String type = sc.nextLine();

            String query = "INSERT INTO services(vehicle_id,service_type,status) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, vehicleId);
            ps.setString(2, type);
            ps.setString(3, "Pending");

            ps.executeUpdate();
            System.out.println("Service Booked!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
