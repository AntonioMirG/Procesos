class HiloOperacionRunnable implements Runnable {
    private int a, b;
    private String operacion;

    public HiloOperacionRunnable(int a, int b, String operacion) {
        this.a = a;
        this.b = b;
        this.operacion = operacion;
    }

    public void run() {
        switch (operacion) {
            case "suma" -> System.out.println(a + " + " + b + " = " + (a + b));
            case "resta" -> System.out.println(a + " - " + b + " = " + (a - b));
            case "mult" -> System.out.println(a + " * " + b + " = " + (a * b));
            case "div" -> System.out.println(a + " / " + b + " = " + (a / b));
        }
    }
}

public class DividirOperacion {
    public static void main(String[] args) {
        new Thread(new HiloOperacionRunnable(10, 5, "suma")).start();
        new Thread(new HiloOperacionRunnable(10, 5, "mult")).start();
    }
}
