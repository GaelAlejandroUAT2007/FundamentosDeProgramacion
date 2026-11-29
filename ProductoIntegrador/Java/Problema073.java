import java.util.Scanner;

public class Problema073 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = 0;
        int i = 0;
        int c = 0;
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
        System.out.print("Divisor: ");
        d = sc.nextInt();
        for (i = 0; i <= 4; i++) {
            if (n[i] % d == 0) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
