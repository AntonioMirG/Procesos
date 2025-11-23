import java.util.ArrayList;
import java.util.List;

public class Main {
    
    private static final int PARKING_SPACES = 4; // Número limitado de espacios
    private static final int NUM_CARS = 10;     // Número total de coches que intentan aparcar

    public static void main(String[] args) throws InterruptedException {
        
        // Instancia el objeto compartido
        Parking parking = new Parking(PARKING_SPACES);
        
        // Crea y lanza todos los hilos de coche
        List<Thread> threads = new ArrayList<>();
        for (int i = 1; i <= NUM_CARS; i++) {
            Car car = new Car(i, parking);
            Thread t = new Thread(car);
            threads.add(t);
            t.start();
        }

        // Esperar a que todos los coches terminen su ciclo (aparcar y salir)
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("\n--- Proceso finalizado ---");
    }
}