import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingService service = new ParkingService();

        while (true) {
            System.out.println("\n===== Parking Management System =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Parked Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Exit Vehicle");
            System.out.println("5. View Exit History");
            System.out.println("6. Total Parked Vehicles");
            System.out.println("7. Exit Program");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String vNo = sc.nextLine();
                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();
                    System.out.print("Enter Vehicle Type: ");
                    String type = sc.nextLine();
                    service.addVehicle(vNo, owner, type);
                    break;
                case 2:
                    service.viewVehicles();
                    break;
                case 3:
                    System.out.print("Enter Vehicle Number to Search: ");
                    service.searchVehicle(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter Vehicle Number to Exit: ");
                    service.exitVehicle(sc.nextLine());
                    break;
                case 5:
                    service.viewExitHistory();
                    break;
                case 6:
                    service.totalVehicles();
                    break;
                case 7:
                    System.out.println("Exiting Program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}