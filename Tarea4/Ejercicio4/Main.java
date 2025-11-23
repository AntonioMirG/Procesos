
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final int NUM_PERSONS = 10;
    private static final int INCREMENTS_PER_PERSON = 1000;
    private static final int EXPECTED_RESULT = NUM_PERSONS * INCREMENTS_PER_PERSON;

    public static void main(String[] args) throws InterruptedException {

        System.out.println("--- 1. SIMULACIÓN CON ERROR (SIN synchronized) ---");
        // El resultado será menor que 10000 debido a la condición de carrera.
        simulate(false);

        System.out.println("\n--- 2. SIMULACIÓN CORREGIDA (CON synchronized) ---");
        // El resultado será exactamente 10000.
        simulate(true);
    }

    private static void simulate(boolean useSynchronization) throws InterruptedException {

        Counter counter = new Counter();
        List<Thread> threads = new ArrayList<>();

        // Declarar e iniciar todos los hilos
        for (int i = 0; i < NUM_PERSONS; i++) {
            Person person = new Person(counter, useSynchronization);
            threads.add(new Thread(person));
        }

        for (Thread thread : threads) {
            thread.start();
        }

        // Esperar a que todos los hilos terminen (join)
        for (Thread thread : threads) {
            thread.join();
        }

        // Imprimir y verificar el resultado
        int finalCount = counter.getCount();
        System.out.println("Resultado ESPERADO: " + EXPECTED_RESULT);
        System.out.println("**Resultado FINAL: " + finalCount + "**");

        if (finalCount != EXPECTED_RESULT) {
            System.err.println("❌ ERROR: El resultado NO coincide. Condición de carrera detectada.");
        } else {
            System.out.println("✅ OK: El resultado coincide. El error ha sido solucionado.");
        }
    }
}
