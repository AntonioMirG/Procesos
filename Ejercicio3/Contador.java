
public class Contador {

    // Clase que lleva la cuenta
    static class Counter {

        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    // Clase que representa a una persona (un hilo)
    static class Person extends Thread {

        private Counter counter;

        public Person(Counter counter) {
            this.counter = counter;
        }

        public void run() {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        }
    }

    // Método principal
    public static void main(String[] args) {
        Counter contador = new Counter();
        Person[] personas = new Person[10];

        for (int i = 0; i < personas.length; i++) {
            personas[i] = new Person(contador);
            personas[i].start();
        }

        for (Person p : personas) {
            try {
                p.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Valor final del contador: " + contador.getCount());
    }
}
