public class Runtime2 {
    public static void main(String[] args) {
        int procesadores = Runtime.getRuntime().availableProcessors();
        System.out.println("Número de procesadores disponibles: " + procesadores);
    }
}
