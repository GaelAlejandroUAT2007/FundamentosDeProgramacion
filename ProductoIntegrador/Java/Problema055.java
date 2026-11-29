import java.util.Scanner;

public class Problema055 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int b = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        System.out.print("Numero Base 10: ");
        n = sc.nextInt();
        System.out.print("Convertir a base: ");
        b = sc.nextInt();
        while (n > 0) {
            d = n % b;
            n /= b;
            i = i * 10 + d;
        }
        while (i > 0) {
            d = i % 10;
            i /= 10;
            r = r * 10 + d;
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
