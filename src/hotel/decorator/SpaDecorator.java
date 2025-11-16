package hotel.decorator;

import hotel.model.Room;

public class SpaDecorator extends RoomDecorator {
    public SpaDecorator(Room room) {
        super(room);
    }

    public String getDescription() {
        return room.getDescription() + " + spa";
    }

    public double getCostPerNight() {
        return room.getCostPerNight() + 120000.0;
    }
}