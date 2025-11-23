
import java.util.concurrent.ThreadLocalRandom;

class TabletopProducer implements Runnable {

    private final WareHouse warehouse;
    private final String name;

    public TabletopProducer(WareHouse warehouse, String name) {
        this.warehouse = warehouse;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                warehouse.storeTabletop(name);
                // Tiempo de producción simulado
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 2000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
