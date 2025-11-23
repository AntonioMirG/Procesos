class TableMaker implements Runnable {
    private final WareHouse warehouse;
    private final String name;

    public TableMaker(WareHouse warehouse, String name) {
        this.warehouse = warehouse;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                warehouse.buildTable(name);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}