import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema099 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        c = CantidadDigitos(n);
        System.out.println();
        System.out.println("Cant. Digitos: " + c);
    }

    public static int CantidadDigitos(int num) {
        int c = 0;
        while (num > 0) {
            num = num / 10;
            c += 1;
        }
        return c;
    }
}
