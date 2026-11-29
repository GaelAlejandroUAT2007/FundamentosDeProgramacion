import java.util.Scanner;

public class Problema060 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = 0;
        int sp = 0;
        int si = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        for (i = 1; i <= n; i += 2) {
            si += i;
        }
        for (i = 2; i <= n; i += 2) {
            sp += i;
        }
        System.out.println();
        System.out.println("Suma pares: " + sp);
        System.out.println("Suma impares: " + si);
    }
}
