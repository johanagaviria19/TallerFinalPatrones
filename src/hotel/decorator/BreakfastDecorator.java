package hotel.decorator;

import hotel.model.Room;

public class BreakfastDecorator extends RoomDecorator {
    public BreakfastDecorator(Room room) {
        super(room);
    }

    public String getDescription() {
        return room.getDescription() + " + desayuno";
    }

    public double getCostPerNight() {
        return room.getCostPerNight() + 20000.0;
    }
}