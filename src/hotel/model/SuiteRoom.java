package hotel.model;

public class SuiteRoom implements Room {
    public String getDescription() {
        return "Suite";
    }

    public double getCostPerNight() {
        return 400000.0;
    }
}