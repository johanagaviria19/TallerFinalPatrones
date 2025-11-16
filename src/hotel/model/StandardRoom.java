package hotel.model;

public class StandardRoom implements Room {
    public String getDescription() {
        return "Habitación estándar";
    }

    public double getCostPerNight() {
        return 150000.0;
    }
}