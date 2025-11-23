
import java.util.concurrent.ThreadLocalRandom;

class LegProducer implements Runnable {

    private final WareHouse warehouse;
    private final String name;

    public LegProducer(WareHouse warehouse, String name) {
        this.warehouse = warehouse;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                warehouse.storeLeg(name);
                // Tiempo de producción simulado
                Thread.sleep(ThreadLocalRandom.current().nextInt(200, 600));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
