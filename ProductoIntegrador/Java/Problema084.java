import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema084 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tmp = 0;
        int i = 0;
        int j = 0;
        int LS = 0;
        int[][] n = new int[3][2];
        System.out.print("Numero (0,0): ");
        n[0][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (0,1): ");
        n[0][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,0): ");
        n[1][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,1): ");
        n[1][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (2,0): ");
        n[2][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (2,1): ");
        n[2][1] = Integer.parseInt(br.readLine().trim());
        LS = 2;
        for (i = 0;i<=LS - 1; i++) {
            for (j = 0;j<=LS - 1; j++) {
                if (n[j][0] > n[j + 1][0]) {
                    tmp = n[j][0];
                    n[j][0] = n[j + 1][0];
                    n[j + 1][0] = tmp;
                }
                if (n[j][1] > n[j + 1][1]) {
                    tmp = n[j][1];
                    n[j][1] = n[j + 1][1];
                    n[j + 1][1] = tmp;
                }
            }
        }
        System.out.println();
        System.out.print("Ordenado por columnas\n");
        System.out.println("Numero (0,0): " + n[0][0]);
        System.out.println("Numero (0,1): " + n[0][1]);
        System.out.println("Numero (1,0): " + n[1][0]);
        System.out.println("Numero (1,1): " + n[1][1]);
        System.out.println("Numero (2,0): " + n[2][0]);
        System.out.println("Numero (2,1): " + n[2][1]);
    }
}
