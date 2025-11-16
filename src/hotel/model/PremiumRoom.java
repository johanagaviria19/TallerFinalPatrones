package hotel.model;

public class PremiumRoom implements Room {
    public String getDescription() {
        return "Habitación premium";
    }

    public double getCostPerNight() {
        return 250000.0;
    }
}