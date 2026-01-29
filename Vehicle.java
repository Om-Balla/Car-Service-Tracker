import java.sql.*;
import java.util.Scanner;

public class Vehicle {

    public static void addVehicle(int userId) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Vehicle Number: ");
            String number = sc.nextLine();
            System.out.print("Model: ");
            String model = sc.nextLine();

            String query = "INSERT INTO vehicles(user_id,vehicle_number,model) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setString(2, number);
            ps.setString(3, model);

            ps.executeUpdate();
            System.out.println("Vehicle Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
