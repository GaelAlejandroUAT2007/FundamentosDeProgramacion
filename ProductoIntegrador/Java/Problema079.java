import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema079 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int s0 = 0;
        int s1 = 0;
        int s2 = 0;
        int i = 0;
        int j = 0;
        int[][] n = new int[4][3];
        System.out.print("Numero (0,0): ");
        n[0][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (0,1): ");
        n[0][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (0,2): ");
        n[0][2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,0): ");
        n[1][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,1): ");
        n[1][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (1,2): ");
        n[1][2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (2,0): ");
        n[2][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (2,1): ");
        n[2][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (2,2): ");
        n[2][2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (3,0): ");
        n[3][0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (3,1): ");
        n[3][1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero (3,2): ");
        n[3][2] = Integer.parseInt(br.readLine().trim());
        for (i = 0; i<=3; i++) {
            s0 += n[i][0];
            s1 += n[i][1];
            s2 += n[i][2];
        }
        System.out.println();
        System.out.println("Suma Col. 0: " + s0);
        System.out.println("Suma Col. 1: " + s1);
        System.out.println("Suma Col. 2: " + s2);
    }
}
