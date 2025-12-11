package sabores.service;

import sabores.modelo.Reserva;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de reservas.
 * Gestiona las reservas realizadas por los clientes.
 */
public class ReservaService {

    private List<Reserva> reservas = new ArrayList<>();

    public void registrarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public List<Reserva> obtenerReservas() {
        return reservas;
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }

        for (Reserva r : reservas) {
            System.out.println(r);
        }
    }
}
