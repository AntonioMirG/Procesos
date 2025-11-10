public class Tictac {
    public static void main(String[] args) {
        Thread tic = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("TIC");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Hilo TIC interrumpido.");
            }
        });

        Thread tac = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("TAC");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Hilo TAC interrumpido.");
            }
        });

        tic.start();
        tac.start();
    }
}
