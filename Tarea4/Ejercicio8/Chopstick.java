
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Chopstick {

    private final int id;
    private final Lock lock;

    public Chopstick(int id) {
        this.id = id;
        this.lock = new ReentrantLock();
    }

    public int getId() {
        return id;
    }

    public boolean pickUp() {
        // Tenta adquirir el bloqueo del palillo
        return lock.tryLock();
    }

    public void putDown() {
        if (lock.tryLock()) {
            // Este tryLock solo es para verificar, el lock.unlock() funciona directamente.
            // Para simplificar, asumiremos que quien lo suelta es quien lo tomó.
            lock.unlock();
        }
    }

    // Método alternativo, simple y que garantiza la toma si está disponible
    public void acquire() {
        lock.lock();
    }

    public void release() {
        lock.unlock();
    }
}
