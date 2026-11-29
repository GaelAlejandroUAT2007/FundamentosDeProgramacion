import java.util.Scanner;

public class Problema074 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = 0;
        int i = 0;
        int j = 0;
        boolean flag = false;
        int[] n = new int[5];
        System.out.print("Numero 1: ");
        n[0] = sc.nextInt();
        System.out.print("Numero 2: ");
        n[1] = sc.nextInt();
        System.out.print("Numero 3: ");
        n[2] = sc.nextInt();
        System.out.print("Numero 4: ");
        n[3] = sc.nextInt();
        System.out.print("Numero 5: ");
        n[4] = sc.nextInt();
        for (i = 0; i<= 4; i++) {
            flag = true;
            for (j = 2; j<=n[i]/2; j++) {
                if (n[i] % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
