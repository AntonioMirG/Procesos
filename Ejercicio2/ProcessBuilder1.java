
import java.io.File;

public class ProcessBuilder1 {

    public static void main(String[] args) {
        try {
            String comando = System.getProperty("os.name").toLowerCase().contains("win")
                    ? "ipconfig"
                    : "ifconfig";

            ProcessBuilder pb = new ProcessBuilder(comando.split(" "));
            pb.redirectOutput(new File("salida.txt"));

            pb.start();
            System.out.println("Salida guardada en 'salida.txt'");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
