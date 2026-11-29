import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema070 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        System.out.print("Divisor: ");
        d = Integer.parseInt(br.readLine().trim());
        for (i = n - 1; i >= 1; i-=1) {
            if (i % d == 0) {
                r = i;
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
