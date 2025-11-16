package hotel.decorator;

import hotel.model.Room;

public abstract class RoomDecorator implements Room {
    protected final Room room;

    protected RoomDecorator(Room room) {
        this.room = room;
    }
}