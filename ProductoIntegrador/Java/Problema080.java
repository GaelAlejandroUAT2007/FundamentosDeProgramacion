import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema080 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int cp = 0;
        int ci = 0;
        int i = 0;
        int j = 0;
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
        for (i = 0;i<=2;i++) {
            for (j = 0;j<=1; j++) {
                if (n[i][j] % 2 == 0) {
                    cp += 1;
                }
                else {
                    ci += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cant. Pares: " + cp);
        System.out.println("Cant. Impares: " + ci);
    }
}
