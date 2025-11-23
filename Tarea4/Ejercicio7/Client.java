class Client implements Runnable {
    private final Restaurant restaurant;
    private final String name;

    public Client(int id, Restaurant restaurant) {
        this.name = "Cliente " + id;
        this.restaurant = restaurant;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " ha llegado al restaurante.");
            restaurant.takeSoup(name);
            System.out.println("<< 🚶 " + name + " terminó y se fue.");
        } catch (InterruptedException e) {
            System.out.println(name + " fue interrumpido mientras esperaba.");
            Thread.currentThread().interrupt();
        }
    }
}