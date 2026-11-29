import java.util.Scanner;

public class Problema047 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = 0;
        int m = 0;
        int n = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        while (n > 0) {
            d = n % 10;
            if (d > m) {
                m = d;
            }
            n /= 10;
        }
        System.out.println();
        System.out.println("Digito mayor: " + m);
    }
}
