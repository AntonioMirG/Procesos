import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ProcessBuilder2 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Por favor, introduce un comando como argumento.");
            return;
        }

        try {
            ProcessBuilder pb = new ProcessBuilder(args);
            Process proceso = pb.start();

            BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            lector.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
