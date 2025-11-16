package hotel.factory;

import hotel.model.PremiumRoom;
import hotel.model.Room;
import hotel.model.RoomType;
import hotel.model.StandardRoom;
import hotel.model.SuiteRoom;

public class RoomFactory {
    public Room create(RoomType type) {
        switch (type) {
            case ESTANDAR:
                return new StandardRoom();
            case PREMIUM:
                return new PremiumRoom();
            case SUITE:
                return new SuiteRoom();
            default:
                return new StandardRoom();
        }
    }
}