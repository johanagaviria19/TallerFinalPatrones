package hotel.model;

import java.time.LocalDate;
import hotel.util.Money;
import java.time.temporal.ChronoUnit;

public class Reservation {
    private final Client cliente;
    private final Room habitacion;
    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;

    public Reservation(Client cliente, Room habitacion, LocalDate fechaInicio, LocalDate fechaFin) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Client getCliente() {
        return cliente;
    }

    public Room getHabitacion() {
        return habitacion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public long getNoches() {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }

    public double getCostoTotal() {
        long noches = getNoches();
        if (noches < 0) return 0;
        return habitacion.getCostPerNight() * noches;
    }

    public String resumen() {
        return cliente.getNombre() + " | " + habitacion.getDescription() + " | " + fechaInicio + " a " + fechaFin + " | " + Money.format(getCostoTotal());
    }
}