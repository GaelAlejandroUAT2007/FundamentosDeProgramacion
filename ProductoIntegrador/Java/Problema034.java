import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema034 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char c = ' ';
        char n = ' ';
        int mp = 0;
        System.out.print("Colegio: ");
        c = br.readLine().trim().charAt(0);
        System.out.print("Nivel: ");
        n = br.readLine().trim().charAt(0);
        if (c == 'N') {
            if (n == 'A') {
                mp = 300;
            }
            else if (n == 'B') {
                mp = 200;
            }
            else if (n == 'C') {
                mp = 100;
            }
        }
        else if (c == 'P') {
            if (n == 'A') {
                mp = 400;
            }
            else if (n == 'B') {
                mp = 300;
            }
            else if (n == 'C') {
                mp = 200;
            }
        }
        System.out.println();
        System.out.println("Monto a pagar: " + mp);
    }
}
