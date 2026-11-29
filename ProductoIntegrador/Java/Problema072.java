import java.util.Scanner;

public class Problema072 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = 0;
        int i = 0;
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
        for (i = 0; i <= 4; i++) {
            if (n[i] > m) {
                m = n[i];
            }
        }
        System.out.println();
        System.out.println("Mayor: " + m);
    }
}
