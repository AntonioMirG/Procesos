
import java.util.concurrent.ThreadLocalRandom;

public class Philosopher implements Runnable {

    private final int id;
    private final Chopstick leftChopstick;
    private final Chopstick rightChopstick;
    private final boolean avoidDeadlock; // Flag para cambiar el comportamiento

    private int mealsEaten = 0;

    // Constructor que define el orden de adquisición
    public Philosopher(int id, Chopstick left, Chopstick right, boolean avoidDeadlock) {
        this.id = id;
        this.leftChopstick = left;
        this.rightChopstick = right;
        this.avoidDeadlock = avoidDeadlock;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted() && mealsEaten < 3) { // Limitar a 3 comidas para la demo
                think();
                if (avoidDeadlock) {
                    eatSafely();
                } else {
                    eatDangerously(); // Causa potencial de Deadlock
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Filósofo " + id + " ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }
    }

    // --- Lógica de Deadlock (Adquisición asimétrica) ---
    private void eatDangerously() throws InterruptedException {
        // 1. Intentar adquirir el palillo DERECHO primero.
        rightChopstick.acquire();
        System.out.println("🥢 Filósofo " + id + " tomó palillo DERECHO (" + rightChopstick.getId() + ")");

        // Pequeña pausa para aumentar la probabilidad de Deadlock
        Thread.sleep(ThreadLocalRandom.current().nextInt(10, 50));

        // 2. Intentar adquirir el palillo IZQUIERDO. Si el vecino ya lo tiene, se bloqueará (DEADLOCK)
        leftChopstick.acquire();
        System.out.println("🥢 Filósofo " + id + " tomó palillo IZQUIERDO (" + leftChopstick.getId() + ")");

        // 3. ¡COMER!
        eat();

        // 4. Dejar palillos
        rightChopstick.release();
        leftChopstick.release();
    }

    // --- Lógica de Prevención (Jerarquía de Recursos) ---
    private void eatSafely() throws InterruptedException {
        // La solución más simple: el filósofo 4 (último) debe intentar tomar el palillo izquierdo primero.
        // O: TODOS los filósofos adquieren el palillo con el ID más bajo primero.

        // Determinar qué palillo tiene el ID más bajo
        Chopstick first = (rightChopstick.getId() < leftChopstick.getId()) ? rightChopstick : leftChopstick;
        Chopstick second = (rightChopstick.getId() < leftChopstick.getId()) ? leftChopstick : rightChopstick;

        // 1. Adquirir el palillo de menor ID
        first.acquire();
        System.out.println("✅ Filósofo " + id + " tomó palillo (" + first.getId() + ") [PRIORIDAD]");

        // 2. Adquirir el palillo de mayor ID
        second.acquire();
        System.out.println("✅ Filósofo " + id + " tomó palillo (" + second.getId() + ")");

        // 3. ¡COMER!
        eat();

        // 4. Dejar palillos
        first.release();
        second.release();
    }

    private void think() throws InterruptedException {
        System.out.println("🤔 Filósofo " + id + " está pensando...");
        Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1500));
    }

    private void eat() throws InterruptedException {
        mealsEaten++;
        System.out.println("🍽️ Filósofo " + id + " está COMIENDO (Comida #" + mealsEaten + ").");
        Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1000));
    }
}
