import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice, userId = -1;

        do {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> User.register();
                case 2 -> userId = User.login();
            }
        } while (choice != 3 && userId == -1);

        if (userId != -1) {
            do {
                System.out.println("\n1. Add Vehicle");
                System.out.println("2. Book Service");
                System.out.println("3. Logout");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> Vehicle.addVehicle(userId);
                    case 2 -> Service.bookService();
                }
            } while (choice != 3);
        }
    }
}
