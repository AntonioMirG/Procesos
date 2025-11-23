import java.util.concurrent.ThreadLocalRandom;

public class Parking {
    private final int totalSpaces;
    private int availableSpaces;

    public Parking(int totalSpaces) {
        this.totalSpaces = totalSpaces;
        this.availableSpaces = totalSpaces;
        System.out.println("Estacionamiento creado con " + totalSpaces + " espacios.");
    }

    /**
     * Sincronizado: Solo un coche puede intentar aparcar a la vez.
     */
    public synchronized void park(String carName) throws InterruptedException {
        // Mientras no haya espacios disponibles, el coche debe esperar.
        while (availableSpaces == 0) {
            System.out.println("    🅿️  Estacionamiento lleno. El " + carName + " tiene que esperar.");
            // El coche libera el monitor y entra en estado de espera (WAITING).
            wait();
        }

        // Una vez que sale del bucle (hay espacio)
        availableSpaces--;
        System.out.println(">> ✅ " + carName + " ha aparcado. Espacios restantes: " + availableSpaces + "/" + totalSpaces);
    }

    /**
     * Sincronizado: Solo un coche puede salir a la vez.
     */
    public synchronized void unpark(String carName) {
        availableSpaces++;
        System.out.println("<< 🚪 " + carName + " ha dejado un espacio libre. Espacios restantes: " + availableSpaces + "/" + totalSpaces);

        // Notifica a todos los hilos que están esperando (wait()) que un espacio está libre.
        notifyAll();
    }
}