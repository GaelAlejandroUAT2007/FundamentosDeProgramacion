import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema102 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] n = new int[4];
        System.out.print("Numero 1: ");
        n[0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n[1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 3: ");
        n[2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 4: ");
        n[3] = Integer.parseInt(br.readLine().trim());
        Ordenar(n);
        System.out.println();
        System.out.print("Ordenado \n");
        System.out.println("Numero 1: " + n[0]);
        System.out.println("Numero 2: " + n[1]);
        System.out.println("Numero 3: " + n[2]);
        System.out.println("Numero 4: " + n[3]);
    }

    public static void Ordenar(int[] n) {
        int tmp = 0;
        int i = 0;
        int j = 0;
        int LI = 0;
        int LS = 0;
        LI = 0;
        LS = 3;
        for (i = LI; i <= LS - 1; i++) {
            for (j = LI; j <= LS - 1; j++) {
                if (n[j] > n[j + 1]) {
                    tmp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = tmp;
                }
            }
        }
    }
}
