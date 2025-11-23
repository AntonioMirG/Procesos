class Cook implements Runnable {
    private final Restaurant restaurant;

    public Cook(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                restaurant.cookSoup();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}