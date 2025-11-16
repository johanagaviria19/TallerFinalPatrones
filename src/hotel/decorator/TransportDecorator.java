package hotel.decorator;

import hotel.model.Room;

public class TransportDecorator extends RoomDecorator {
    public TransportDecorator(Room room) {
        super(room);
    }

    public String getDescription() {
        return room.getDescription() + " + transporte";
    }

    public double getCostPerNight() {
        return room.getCostPerNight() + 35000.0;
    }
}