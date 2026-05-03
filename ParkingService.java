import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ParkingService {
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    ArrayList<ExitHistory> history = new ArrayList<>();

    public void addVehicle(String vehicleNo, String ownerName, String vehicleType) {
        for (Vehicle v : vehicles) {
            if (v.vehicleNo.equalsIgnoreCase(vehicleNo)) {
                System.out.println("Vehicle already parked!");
                return;
            }
        }
        vehicles.add(new Vehicle(vehicleNo, ownerName, vehicleType));
        System.out.println("Vehicle Added Successfully!");
    }

    public void viewVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles parked.");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v.vehicleNo + " | " + v.ownerName + " | " + v.vehicleType + " | " + v.entryTime);
        }
    }

    public void searchVehicle(String vehicleNo) {
        for (Vehicle v : vehicles) {
            if (v.vehicleNo.equalsIgnoreCase(vehicleNo)) {
                System.out.println("Found: " + v.vehicleNo + " | " + v.ownerName + " | " + v.vehicleType);
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    public void exitVehicle(String vehicleNo) {
        Vehicle found = null;
        for (Vehicle v : vehicles) {
            if (v.vehicleNo.equalsIgnoreCase(vehicleNo)) {
                found = v;
                break;
            }
        }

        if (found == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        LocalDateTime exitTime = LocalDateTime.now();
        long hours = Duration.between(found.entryTime, exitTime).toHours();
        if (hours == 0) hours = 1;

        double fee = hours * 20;

        history.add(new ExitHistory(found.vehicleNo, found.entryTime, exitTime, fee));
        vehicles.remove(found);

        System.out.println("Vehicle Exited Successfully!");
        System.out.println("Parking Fee: Rs." + fee);
    }

    public void viewExitHistory() {
        if (history.isEmpty()) {
            System.out.println("No exit history found.");
            return;
        }
        for (ExitHistory e : history) {
            System.out.println(e.vehicleNo + " | " + e.entryTime + " | " + e.exitTime + " | Rs." + e.fee);
        }
    }

    public void totalVehicles() {
        System.out.println("Total Parked Vehicles: " + vehicles.size());
    }
}