import java.util.Scanner;

public class Problema070 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        System.out.print("Divisor: ");
        d = sc.nextInt();
        for (i = n - 1; i >= 1; i-=1) {
            if (i % d == 0) {
                r = i;
                break;
            }
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
