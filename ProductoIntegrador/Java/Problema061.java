import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema061 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        for (i = 1; i<= n; i++) {
            c = c + (2 * i - 1);
        }
        System.out.println();
        System.out.println("Cuadrado: " + c);
    }
}
