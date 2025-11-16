package hotel.services;

import hotel.model.Reservation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReservationRepository {
    private final List<Reservation> data = new ArrayList<>();

    public void add(Reservation r) {
        data.add(r);
    }

    public List<Reservation> list() {
        return Collections.unmodifiableList(data);
    }
}