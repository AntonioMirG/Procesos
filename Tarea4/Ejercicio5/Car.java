import java.util.concurrent.ThreadLocalRandom;

public class Car implements Runnable {
    private final String name;
    private final Parking parking;

    public Car(int id, Parking parking) {
        this.name = "Coche " + id;
        this.parking = parking;
    }

    @Override
    public void run() {
        try {
            // 1. Intentar Aparcar
            System.out.println(name + " listo para aparcar.");
            parking.park(name);

            // 2. Tiempo Aparcado (Simulación de ocupación)
            int parkingTime = ThreadLocalRandom.current().nextInt(1000, 3000); // 1 a 3 segundos
            Thread.sleep(parkingTime);

            // 3. Salir del Estacionamiento
            parking.unpark(name);

        } catch (InterruptedException e) {
            System.out.println(name + " fue interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}