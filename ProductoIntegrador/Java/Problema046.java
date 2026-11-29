import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema046 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int d = 0;
        int c = 0;
        int n = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        while (n > 0) {
            d = n % 10;
            if (d % 2 == 0) {
                c += 1;
            }
            n /= 10;
        }
        System.out.println();
        System.out.println("Cant. Digito pares: " + c);
    }
}
