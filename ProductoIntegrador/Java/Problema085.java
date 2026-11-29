import java.util.Scanner;

public class Problema085 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tmp = 0;
        int i = 0;
        int j = 0;
        int x = 0;
        int LS = 0;
        int[][] n = new int[3][3];
        int[] o = new int[9];
        System.out.print("Numero (0,0): ");
        n[0][0] = sc.nextInt();
        System.out.print("Numero (0,1): ");
        n[0][1] = sc.nextInt();
        System.out.print("Numero (0,2): ");
        n[0][2] = sc.nextInt();
        System.out.print("Numero (1,0): ");
        n[1][0] = sc.nextInt();
        System.out.print("Numero (1,1): ");
        n[1][1] = sc.nextInt();
        System.out.print("Numero (1,2): ");
        n[1][2] = sc.nextInt();
        System.out.print("Numero (2,0): ");
        n[2][0] = sc.nextInt();
        System.out.print("Numero (2,1): ");
        n[2][1] = sc.nextInt();
        System.out.print("Numero (2,2): ");
        n[2][2] = sc.nextInt();
        x = 0;
        for (i = 0; i<=2; i++) {
            for (j = 0; j<=2; j++) {
                o[x] = n[i][j];
                x++;
            }
        }
        LS = o.length - 1;
        for (i = 0;i<=LS - 1;i++) {
            for (j = 0; j <= LS - 1; j++) {
                if (o[j] > o[j + 1]) {
                    tmp = o[j + 1];
                    o[j + 1] = o[j];
                    o[j] = tmp;
                }
            }
        }
        x = 0;
        for (i = 0; i<=2; i++) {
            for (j = 0; j<=2; j++) {
                n[i][j] = o[x];
                x++;
            }
        }
        System.out.println();
        System.out.print("Ordenado\n");
        System.out.println("Numero (0,0): " + n[0][0]);
        System.out.println("Numero (0,1): " + n[0][1]);
        System.out.println("Numero (0,2): " + n[0][2]);
        System.out.println("Numero (1,0): " + n[1][0]);
        System.out.println("Numero (1,1): " + n[1][1]);
        System.out.println("Numero (1,2): " + n[1][2]);
        System.out.println("Numero (2,0): " + n[2][0]);
        System.out.println("Numero (2,1): " + n[2][1]);
        System.out.println("Numero (2,2): " + n[2][2]);
    }
}
