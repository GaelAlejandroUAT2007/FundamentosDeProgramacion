import java.util.Scanner;

public class Problema081 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nb = 0;
        int i = 0;
        int j = 0;
        int p1 = 0;
        int p2 = 0;
        String r = "";
        int[][] n = new int[4][3];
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
        System.out.print("Numero (3,0): ");
        n[3][0] = sc.nextInt();
        System.out.print("Numero (3,1): ");
        n[3][1] = sc.nextInt();
        System.out.print("Numero (3,2): ");
        n[3][2] = sc.nextInt();
        System.out.print("Numero a buscar: ");
        nb = sc.nextInt();
        r = "NO EXISTE";
        p1 = -1;
        p2 = -1;
        for (i = 0; i<=3;i++) {
            for (j = 0;j<=2;j++) {
                if (n[i][j] == nb) {
                    r = "SI EXISTE";
                    p1 = i;
                    p2 = j;
                    break;
                }
            }
            if (r.equals("SI EXISTE")) {
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
        System.out.println("Posicion 1era Dim.: " + p1);
        System.out.println("Posicion 2da Dim.: " + p2);
    }
}
