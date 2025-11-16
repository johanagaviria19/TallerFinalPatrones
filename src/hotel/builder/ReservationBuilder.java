package hotel.builder;

import hotel.decorator.BreakfastDecorator;
import hotel.decorator.SpaDecorator;
import hotel.decorator.TransportDecorator;
import hotel.model.Client;
import hotel.model.Reservation;
import hotel.model.Room;

import java.time.LocalDate;

public class ReservationBuilder {
    private Client cliente;
    private Room habitacion;
    private LocalDate inicio;
    private LocalDate fin;
    private boolean desayuno;
    private boolean spa;
    private boolean transporte;

    public ReservationBuilder withCliente(Client cliente) {
        this.cliente = cliente;
        return this;
    }

    public ReservationBuilder withHabitacion(Room habitacion) {
        this.habitacion = habitacion;
        return this;
    }

    public ReservationBuilder withFechas(LocalDate inicio, LocalDate fin) {
        this.inicio = inicio;
        this.fin = fin;
        return this;
    }

    public ReservationBuilder withDesayuno(boolean v) {
        this.desayuno = v;
        return this;
    }

    public ReservationBuilder withSpa(boolean v) {
        this.spa = v;
        return this;
    }

    public ReservationBuilder withTransporte(boolean v) {
        this.transporte = v;
        return this;
    }

    public Reservation build() {
        Room r = habitacion;
        if (desayuno) r = new BreakfastDecorator(r);
        if (spa) r = new SpaDecorator(r);
        if (transporte) r = new TransportDecorator(r);
        return new Reservation(cliente, r, inicio, fin);
    }
}