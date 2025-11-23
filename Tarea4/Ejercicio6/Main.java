public class Main {
    public static void main(String[] args) throws InterruptedException {
        WareHouse warehouse = new WareHouse();
        
        // 1. Crear Hilos Productores
        Thread legProducer1 = new Thread(new LegProducer(warehouse, "Prod. Pata 1"));
        Thread tabletopProducer1 = new Thread(new TabletopProducer(warehouse, "Prod. Tablero 1"));
        
        // 2. Crear Hilo Fabricante (Consumidor)
        Thread tableMaker1 = new Thread(new TableMaker(warehouse, "Fabricante 1"));

        // 3. Iniciar todos los procesos
        legProducer1.start();
        tabletopProducer1.start();
        tableMaker1.start();
        
        System.out.println("Simulación iniciada. Ejecutándose durante 15 segundos...");

        // Dejar que la simulación se ejecute por un tiempo limitado
        Thread.sleep(15000); 

        // 4. Detener todos los hilos
        legProducer1.interrupt();
        tabletopProducer1.interrupt();
        tableMaker1.interrupt();
        
        // Esperar la terminación
        legProducer1.join();
        tabletopProducer1.join();
        tableMaker1.join();

        System.out.println("\n--- Simulación finalizada ---");
    }
}