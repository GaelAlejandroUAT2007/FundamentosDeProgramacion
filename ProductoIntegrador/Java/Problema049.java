import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema049 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int n = 0;
        int i = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        while (n > 0) {
            d = n % 10;
            n = n / 10;
            i = i * 10 + d;
        }
        System.out.println();
        System.out.println("Inverso: " + i);
    }
}
