import java.util.concurrent.ThreadLocalRandom;

public class WareHouse {
    // Capacidades Máximas
    private final int MAX_LEGS = 6;
    private final int MAX_TABLETOPS = 2;

    // Estado Actual
    private int legs = 0;
    private int tabletops = 0;

    // Requisitos de Fabricación
    private static final int LEGS_PER_TABLE = 4;
    private static final int TABLETOPS_PER_TABLE = 1;

    /**
     * PRODUCER (Patas): Almacena una pata.
     */
    public synchronized void storeLeg(String producerName) throws InterruptedException {
        // 1. Bloqueo (Condición de Espera del Productor): Si el almacén está lleno de patas, espera.
        while (legs == MAX_LEGS) {
            System.out.println("    ⏸️ ALMACÉN DE PATAS LLENO. " + producerName + " espera.");
            wait();
        }

        // 2. Producción: Deposita la pata
        legs++;
        System.out.println(">> ✅ " + producerName + " depositó una pata. Total de patas: " + legs + "/" + MAX_LEGS);

        // 3. Notificación: Notifica a todos (especialmente al fabricante) que algo ha cambiado.
        notifyAll();
    }

    /**
     * PRODUCER (Tableros): Almacena un tablero.
     */
    public synchronized void storeTabletop(String producerName) throws InterruptedException {
        // 1. Bloqueo (Condición de Espera del Productor): Si el almacén está lleno de tableros, espera.
        while (tabletops == MAX_TABLETOPS) {
            System.out.println("    ⏸️ ALMACÉN DE TABLEROS LLENO. " + producerName + " espera.");
            wait();
        }

        // 2. Producción: Deposita el tablero
        tabletops++;
        System.out.println(">> ✅ " + producerName + " depositó un tablero. Total de tableros: " + tabletops + "/" + MAX_TABLETOPS);

        // 3. Notificación: Notifica a todos (especialmente al fabricante) que algo ha cambiado.
        notifyAll();
    }

    /**
     * CONSUMER (Fabricante de Mesas): Saca los materiales y fabrica una mesa.
     */
    public synchronized void buildTable(String makerName) throws InterruptedException {
        // 1. Bloqueo (Condición de Espera del Consumidor): Si no hay suficientes materiales, espera.
        while (legs < LEGS_PER_TABLE || tabletops < TABLETOPS_PER_TABLE) {
            System.out.println("    🛑 ESPERANDO MATERIALES. " + makerName + " necesita: " +
                               (LEGS_PER_TABLE - legs) + " patas y " + (TABLETOPS_PER_TABLE - tabletops) + " tableros.");
            wait();
        }

        // 2. Consumo: Saca los materiales
        legs -= LEGS_PER_TABLE;
        tabletops -= TABLETOPS_PER_TABLE;
        
        // Simulación del proceso de fabricación
        int buildTime = ThreadLocalRandom.current().nextInt(500, 1500);
        Thread.sleep(buildTime); 

        System.out.println("<< 🔨 " + makerName + " ha fabricado una mesa. Patas restantes: " + legs + ". Tableros restantes: " + tabletops + ".");

        // 3. Notificación: Notifica a los productores que hay espacio libre.
        notifyAll();
    }
}