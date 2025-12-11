package sabores.modelo;

import java.time.LocalDateTime;

/**
 * Representa una reserva hecha por un cliente.
 * Podrá ser gestionada más adelante desde el Controlador.
 */
public class Reserva {

    private String nombreCliente;
    private int numeroPersonas;
    private LocalDateTime fecha;
    private Mesa mesa;

    public Reserva(String nombreCliente, int numeroPersonas, LocalDateTime fecha, Mesa mesa) {
        this.nombreCliente = nombreCliente;
        this.numeroPersonas = numeroPersonas;
        this.fecha = fecha;
        this.mesa = mesa;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Mesa getMesa() {
        return mesa;
    }

    @Override
    public String toString() {
        return "Reserva de " + nombreCliente +
                " para " + numeroPersonas + " personas en " +
                "Mesa " + mesa.getNumero() +
                " el " + fecha;
    }
}
