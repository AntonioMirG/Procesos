public class Person implements Runnable {
    private final Counter counter;
    private final boolean useSync;
    private static final int INCREMENTS = 1000;

    public Person(Counter counter, boolean useSync) {
        this.counter = counter;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        for (int i = 0; i < INCREMENTS; i++) {
            if (useSync) {
                counter.synchronizedIncrement();
            } else {
                counter.increment();
            }
        }
    }
}