import java.util.Random;
import java.util.Scanner;

public class CuentaAtras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        final int[] puntos = {0};

        Thread juego = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                int a = random.nextInt(10);
                int b = random.nextInt(10);
                System.out.print(a + " + " + b + " = ");
                int resp = sc.nextInt();
                if (resp == a + b) puntos[0]++;
            }
        });

        juego.start();

        try {
            for (int i = 10; i > 0; i--) {
                System.out.println("Tiempo restante: " + i);
                Thread.sleep(1000);
            }
            juego.interrupt();
            System.out.println("Tiempo terminado. Puntuación: " + puntos[0]);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
