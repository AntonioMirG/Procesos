
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final int NUM_PHILOSOPHERS = 5;

    public static void main(String[] args) throws InterruptedException {

        // 1. Crear 5 Palillos
        Chopstick[] chopsticks = new Chopstick[NUM_PHILOSOPHERS];
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            chopsticks[i] = new Chopstick(i);
        }

        System.out.println("--- SIMULACIÓN 1: MODELO CON DEADLOCK (Comportamiento Asimétrico) ---");
        // El resultado esperado es que el proceso se quede bloqueado (Deadlock)
        simulate(chopsticks, false, 3000); // 3 segundos de timeout

        System.out.println("\n--- SIMULACIÓN 2: MODELO SIN DEADLOCK (Jerarquía de Recursos) ---");
        // El resultado esperado es que todos los filósofos terminen de comer
        // Se necesitan nuevos palillos para resetear los bloqueos
        chopsticks = new Chopstick[NUM_PHILOSOPHERS];
        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            chopsticks[i] = new Chopstick(i);
        }
        simulate(chopsticks, true, 10000); // 10 segundos para terminar
    }

    private static void simulate(Chopstick[] chopsticks, boolean avoidDeadlock, long timeout) throws InterruptedException {

        List<Thread> philosopherThreads = new ArrayList<>();

        for (int i = 0; i < NUM_PHILOSOPHERS; i++) {
            // El filósofo 'i' tiene el palillo i (derecho) y el palillo (i+1) % 5 (izquierdo)
            Chopstick right = chopsticks[i];
            Chopstick left = chopsticks[(i + 1) % NUM_PHILOSOPHERS];

            Philosopher p = new Philosopher(i, left, right, avoidDeadlock);
            philosopherThreads.add(new Thread(p));
        }

        for (Thread t : philosopherThreads) {
            t.start();
        }

        // Esperar un tiempo limitado para demostrar el deadlock
        Thread.sleep(timeout);

        // Detener e interrumpir los hilos para finalizar la simulación
        for (Thread t : philosopherThreads) {
            t.interrupt();
        }

        // Esperar la terminación
        for (Thread t : philosopherThreads) {
            t.join();
        }

        System.out.println("\n--- Fin de la Simulación ---");
        if (!avoidDeadlock) {
            System.out.println("⚠️ Si la simulación se detuvo abruptamente con algunos hilos todavía 'Comiendo...' o 'Tomando palillo...', el DEADLOCK ocurrió.");
        } else {
            System.out.println("✨ La prevención de Deadlock permitió que todos comieran y terminaran sin bloquearse.");
        }
    }
}
