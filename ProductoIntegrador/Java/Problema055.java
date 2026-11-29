import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema055 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int b = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        System.out.print("Numero Base 10: ");
        n = Integer.parseInt(br.readLine().trim());
        System.out.print("Convertir a base: ");
        b = Integer.parseInt(br.readLine().trim());
        while (n > 0) {
            d = n % b;
            n /= b;
            i = i * 10 + d;
        }
        while (i > 0) {
            d = i % 10;
            i /= 10;
            r = r * 10 + d;
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
