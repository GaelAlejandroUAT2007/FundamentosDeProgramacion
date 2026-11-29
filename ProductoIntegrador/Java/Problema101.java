import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema101 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int s = 0;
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
        s = Sumar(n);
        System.out.println();
        System.out.println("Suma: " + s);
    }

    public static int Sumar(int[] num) {
        int s = 0;
        int i = 0;
        for (i = 0; i <= 4; i++) {
            s += num[i];
        }
        return s;
    }
}
