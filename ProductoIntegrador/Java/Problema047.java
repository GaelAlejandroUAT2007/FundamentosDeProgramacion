import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema047 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int m = 0;
        int n = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        while (n > 0) {
            d = n % 10;
            if (d > m) {
                m = d;
            }
            n /= 10;
        }
        System.out.println();
        System.out.println("Digito mayor: " + m);
    }
}
