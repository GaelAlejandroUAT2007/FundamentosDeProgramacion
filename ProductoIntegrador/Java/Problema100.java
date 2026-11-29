import java.util.Scanner;

public class Problema100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int f = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        f = Factorial(n);
        System.out.println();
        System.out.println("Factorial: " + f);
    }

    public static int Factorial(int num) {
        int i = 0;
        int f = 0;
        f = 1;
        for (i = 1; i<=num; i++) {
            f *= i;
        }
        return f;
    }
}
