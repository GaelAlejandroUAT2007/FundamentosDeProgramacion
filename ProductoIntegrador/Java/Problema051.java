import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema051 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int d = 0;
        int c = 0;
        int r = 0;
        System.out.print("Numerador: ");
        n = Integer.parseInt(br.readLine().trim());
        System.out.print("Denominador: ");
        d = Integer.parseInt(br.readLine().trim());
        while (n >= d) {
            n -= d;
            c++;
        }
        r = n;
        System.out.println();
        System.out.println("Cociente: " + c);
        System.out.println("Residuo: " + r);
    }
}
