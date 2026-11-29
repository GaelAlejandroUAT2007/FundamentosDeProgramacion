import java.util.Scanner;

public class Problema046 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int d = 0;
        int c = 0;
        int n = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        while (n > 0) {
            d = n % 10;
            if (d % 2 == 0) {
                c += 1;
            }
            n /= 10;
        }
        System.out.println();
        System.out.println("Cant. Digito pares: " + c);
    }
}
