import java.util.Scanner;

public class Problema056 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = 0;
        int s = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        for (i = 1; i<=n; i++) {
            s = s + i;
        }
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
