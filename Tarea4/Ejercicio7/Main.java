
import java.util.ArrayList;
import java.util.List;

public class Main {

    // --- Configuración del Ejercicio ---
    private static final int NUM_CLIENTS = 10;
    private static final int BOWL_CAPACITY = 4; // Los tazones que hace el cocinero a la vez

    public static void main(String[] args) throws InterruptedException {

        Restaurant restaurant = new Restaurant(BOWL_CAPACITY);
        List<Thread> clientThreads = new ArrayList<>();

        // 1. Iniciar el cocinero (Productor)
        // Debe ser un hilo continuo, pero se detendrá por el .join()
        Thread cookThread = new Thread(new Cook(restaurant));
        cookThread.start();

        // 2. Iniciar a los clientes (Consumidores)
        for (int i = 1; i <= NUM_CLIENTS; i++) {
            Client client = new Client(i, restaurant);
            Thread t = new Thread(client);
            clientThreads.add(t);
            t.start();

            // Opcional: Para simular la llegada en intervalos
            // Thread.sleep(200); 
        }

        // 3. Esperar a que todos los clientes terminen (coman y se vayan)
        for (Thread thread : clientThreads) {
            thread.join();
        }

        // 4. Detener el cocinero una vez que todos los clientes se fueron
        cookThread.interrupt();
        cookThread.join();

        System.out.println("\n--- Simulación finalizada. Todos los clientes han comido. ---");
    }
}
