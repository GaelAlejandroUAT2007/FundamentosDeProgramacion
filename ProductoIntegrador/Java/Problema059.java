import java.util.Scanner;

public class Problema059 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        for (i = 1; i<=n; i+=5) {
            c += 1;
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
