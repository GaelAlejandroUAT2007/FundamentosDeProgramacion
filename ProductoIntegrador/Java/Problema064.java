import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema064 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double n = 0.0;
        double i = 0.0;
        double s = 0;
        System.out.print("Numero: ");
        n = Double.parseDouble(br.readLine().trim());
        for (i = 1; i <= n - 1; i++) {
            s = s + (i / (i + 1));
        }
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
