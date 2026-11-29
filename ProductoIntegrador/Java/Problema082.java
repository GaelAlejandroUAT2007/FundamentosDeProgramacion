import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema082 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int j = 0;
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] c = new int[2][2];
        System.out.print("Arreglos A: \n");
        System.out.print("=========== \n");
        System.out.print("Numero (0,0): ");
        a[0][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (0,1): ");
        a[0][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,0): ");
        a[1][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,1): ");
        a[1][1] = Integer.parseInt(br.readLine().trim());
        System.out.println();
        System.out.print("Arreglos B: \n");
        System.out.print("=========== \n");
        System.out.print("Numero (0,0): ");
        b[0][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (0,1): ");
        b[0][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,0): ");
        b[1][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,1): ");
        b[1][1] = Integer.parseInt(br.readLine().trim());
        for (i = 0; i<=1; i++) {
            for (j = 0; j<=1; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.print("Arreglos C: \n");
        System.out.print("=========== \n");
        System.out.println("Numero (0,0): " + c[0][0]);
        System.out.println("Numero (0,1): " + c[0][1]);
        System.out.println("Numero (1,0): " + c[1][0]);
        System.out.println("Numero (1,1): " + c[1][1]);
    }
}
