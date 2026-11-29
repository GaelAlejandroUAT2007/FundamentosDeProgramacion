import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema073 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int i = 0;
        int c = 0;
        int[] n = new int[5];
        System.out.print("Numero 1: ");
        n[0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n[1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 3: ");
        n[2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 4: ");
        n[3] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 5: ");
        n[4] = Integer.parseInt(br.readLine().trim());
        System.out.print("Divisor: ");
        d = Integer.parseInt(br.readLine().trim());
        for (i = 0; i <= 4; i++) {
            if (n[i] % d == 0) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
