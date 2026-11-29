import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema060 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int n = 0;
        int sp = 0;
        int si = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        for (i = 1; i <= n; i += 2) {
            si += i;
        }
        for (i = 2; i <= n; i += 2) {
            sp += i;
        }
        System.out.println();
        System.out.println("Suma pares: " + sp);
        System.out.println("Suma impares: " + si);
    }
}
