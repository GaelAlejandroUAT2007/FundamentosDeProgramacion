import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema002 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n1 = 0;
        int n2 = 0;
        int c = 0;
        int r = 0;
        System.out.print("Numero 1: ");
        n1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n2 = Integer.parseInt(br.readLine().trim());
        c = n1 / n2;
        r = n1 % n2;
        System.out.println();
        System.out.println("Cociente: " + c);
        System.out.println("Residuo: " + r);
    }
}
