import java.util.Scanner;

public class Problema051 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int d = 0;
        int c = 0;
        int r = 0;
        System.out.print("Numerador: ");
        n = sc.nextInt();
        System.out.print("Denominador: ");
        d = sc.nextInt();
        while (n >= d) {
            n -= d;
            c++;
        }
        r = n;
        System.out.println();
        System.out.println("Cociente: " + c);
        System.out.println("Residuo: " + r);
    }
}
