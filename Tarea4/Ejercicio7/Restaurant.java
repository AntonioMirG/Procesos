
public class Restaurant {

    private final int MAX_BOWLS;
    private int availableBowls;

    public Restaurant(int maxBowls) {
        this.MAX_BOWLS = maxBowls;
        this.availableBowls = 0; // Inicialmente, no hay sopas
        System.out.println("El restaurante abrió. Capacidad máxima de sopas: " + MAX_BOWLS);
    }

    /**
     * CLIENTE (Consumidor): Intenta tomar un tazón de sopa.
     */
    public synchronized void takeSoup(String clientName) throws InterruptedException {
        // 1. Condición de Espera del Consumidor
        while (availableBowls == 0) {
            System.out.println(clientName + " espera. ¡No hay sopa! El cocinero debe despertar.");

            // El último cliente en verificar la condición despierta al cocinero.
            // Para simplificar, asumiremos que el hilo de cliente que ve 0 sopas siempre despierta al cocinero,
            // que luego entrará en la producción y nos notificará.
            notifyAll(); // Despierta al cocinero (u otros hilos)

            wait(); // El cliente espera hasta que haya sopa
        }

        // 2. Consumo
        availableBowls--;
        System.out.println(">> ✅ " + clientName + " come sopa. Tazones restantes: " + availableBowls + "/" + MAX_BOWLS);

        // 3. Condición de Despertar al Productor (La clave del ejercicio)
        // Si este cliente tomó el último tazón, despierta a todos (incluyendo al cocinero)
        if (availableBowls == 0) {
            System.out.println("    🔔 ¡ÚLTIMO TAZÓN! " + clientName + " despierta al cocinero.");
            notifyAll(); // Despierta al cocinero para que empiece a producir
        }
    }

    /**
     * COCINERO (Productor): Prepara 4 (MAX_BOWLS) tazones de sopa y se duerme.
     */
    public synchronized void cookSoup() throws InterruptedException {
        // 1. Condición de Espera del Productor (Duerme si hay sopas)
        while (availableBowls > 0) {
            System.out.println("    😴 El cocinero duerme (hay " + availableBowls + " sopas).");
            wait(); // El cocinero se duerme y libera el monitor
        }

        // 2. Producción (Si availableBowls es 0, el cocinero se despierta y cocina)
        System.out.println("👨‍🍳 El cocinero se despertó. Preparando " + MAX_BOWLS + " tazones de sopa...");
        Thread.sleep(1500); // Simula el tiempo de cocción

        availableBowls = MAX_BOWLS;
        System.out.println("    🎉 Sopa lista. El cocinero hizo " + MAX_BOWLS + " tazones. Total: " + availableBowls);

        // 3. Notificación
        notifyAll(); // Despierta a todos los clientes esperando
    }
}
