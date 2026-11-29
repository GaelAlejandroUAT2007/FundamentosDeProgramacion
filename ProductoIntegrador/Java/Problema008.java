import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema008 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double c = 0.0;
        double r = 0.0;
        double t = 0.0;
        double i = 0.0;
        double m = 0.0;
        System.out.print("Capital: ");
        c = Double.parseDouble(br.readLine().trim());
        System.out.print("Tasa de interes: ");
        r = Double.parseDouble(br.readLine().trim());
        System.out.print("Tiempo: ");
        t = Double.parseDouble(br.readLine().trim());
        m = Math.pow((1 + r / 100), t) * c;
        i = m - c;
        System.out.println();
        System.out.println("Interes: " + i);
        System.out.println("Monto: " + m);
    }
}
