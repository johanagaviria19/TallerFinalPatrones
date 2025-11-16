package hotel.facade;

import hotel.builder.ReservationBuilder;
import hotel.factory.RoomFactory;
import hotel.model.Client;
import hotel.model.Reservation;
import hotel.model.Room;
import hotel.model.RoomType;
import hotel.singleton.SessionManager;

import java.time.LocalDate;

public class ReservationFacade {
    private final RoomFactory factory = new RoomFactory();

    public Reservation crearReserva(String nombreCliente, String idCliente, RoomType tipo, LocalDate inicio, LocalDate fin, boolean desayuno, boolean spa, boolean transporte) {
        Client c = new Client(idCliente, nombreCliente);
        SessionManager.getInstance().setUsuarioActual(c);
        Room base = factory.create(tipo);
        Reservation r = new ReservationBuilder()
                .withCliente(c)
                .withHabitacion(base)
                .withFechas(inicio, fin)
                .withDesayuno(desayuno)
                .withSpa(spa)
                .withTransporte(transporte)
                .build();
        SessionManager.getInstance().getRepositorio().add(r);
        return r;
    }
}