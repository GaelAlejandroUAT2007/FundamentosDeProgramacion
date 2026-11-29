import java.util.Scanner;

public class Problema017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int r = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        if (!(n % 2 == 0)) {
            r = n * 2;
        }
        else {
            r = n * 3;
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
