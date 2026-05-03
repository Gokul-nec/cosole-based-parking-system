import java.time.LocalDateTime;

public class Vehicle {
    String vehicleNo;
    String ownerName;
    String vehicleType;
    LocalDateTime entryTime;

    public Vehicle(String vehicleNo, String ownerName, String vehicleType) {
        this.vehicleNo = vehicleNo;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.entryTime = LocalDateTime.now();
    }
}