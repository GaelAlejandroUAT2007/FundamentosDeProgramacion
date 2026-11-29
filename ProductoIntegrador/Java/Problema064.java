import java.util.Scanner;

public class Problema064 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n = 0.0;
        double i = 0.0;
        double s = 0;
        System.out.print("Numero: ");
        n = sc.nextDouble();
        for (i = 1; i <= n - 1; i++) {
            s = s + (i / (i + 1));
        }
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
