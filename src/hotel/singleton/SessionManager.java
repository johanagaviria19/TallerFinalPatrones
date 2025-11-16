package hotel.singleton;

import hotel.model.Client;
import hotel.services.ReservationRepository;

public class SessionManager {
    private static final SessionManager instance = new SessionManager();
    private Client usuarioActual;
    private final ReservationRepository repositorio;

    private SessionManager() {
        this.repositorio = new ReservationRepository();
    }

    public static SessionManager getInstance() {
        return instance;
    }

    public void setUsuarioActual(Client c) {
        this.usuarioActual = c;
    }

    public Client getUsuarioActual() {
        return usuarioActual;
    }

    public ReservationRepository getRepositorio() {
        return repositorio;
    }
}