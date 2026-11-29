import java.util.Scanner;

public class Problema008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c = 0.0;
        double r = 0.0;
        double t = 0.0;
        double i = 0.0;
        double m = 0.0;
        System.out.print("Capital: ");
        c = sc.nextDouble();
        System.out.print("Tasa de interes: ");
        r = sc.nextDouble();
        System.out.print("Tiempo: ");
        t = sc.nextDouble();
        m = Math.pow((1 + r / 100), t) * c;
        i = m - c;
        System.out.println();
        System.out.println("Interes: " + i);
        System.out.println("Monto: " + m);
    }
}
