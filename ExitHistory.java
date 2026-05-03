import java.time.LocalDateTime;

public class ExitHistory {
    String vehicleNo;
    LocalDateTime entryTime;
    LocalDateTime exitTime;
    double fee;

    public ExitHistory(String vehicleNo, LocalDateTime entryTime, LocalDateTime exitTime, double fee) {
        this.vehicleNo = vehicleNo;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.fee = fee;
    }
}