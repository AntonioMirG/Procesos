
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Runtime1 {

    public static void main(String[] args) {
        try {
            String comando = System.getProperty("os.name").toLowerCase().contains("win")
                    ? "ipconfig"
                    : "ifconfig";

            Process proceso = Runtime.getRuntime().exec(comando);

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
