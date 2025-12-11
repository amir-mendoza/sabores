package sabores.observer;

/**
 * Interfaz Subject (sujeto observable).
 */
public interface Subject {
    void registrarObserver(Observer o);
    void eliminarObserver(Observer o);
    void notificarObservers(Object evento); // pasamos objeto genérico (usaremos Pedido)
}
