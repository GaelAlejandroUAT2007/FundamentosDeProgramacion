import java.util.Scanner;

public class Problema049 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = 0;
        int n = 0;
        int i = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        while (n > 0) {
            d = n % 10;
            n = n / 10;
            i = i * 10 + d;
        }
        System.out.println();
        System.out.println("Inverso: " + i);
    }
}
