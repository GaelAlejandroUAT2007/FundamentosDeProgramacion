import java.util.Scanner;

public class Problema067 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int f = 0;
        int i = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        f = 1;
        for (i = 1; i<=n; i++) {
            f *= i;
        }
        System.out.println();
        System.out.println("Factorial: " + f);
    }
}
