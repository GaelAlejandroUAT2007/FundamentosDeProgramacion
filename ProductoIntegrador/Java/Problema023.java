import java.util.Scanner;

public class Problema023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = 0.0;
        double b = 0.0;
        double x = 0.0;
        System.out.print("a: ");
        a = sc.nextDouble();
        System.out.print("b: ");
        b = sc.nextDouble();
        if (a != 0) {
            x = -b / a;
        }
        else {
            x = 0;
        }
        System.out.println();
        System.out.println("x: " + x);
    }
}
