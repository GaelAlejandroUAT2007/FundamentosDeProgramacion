import java.util.Scanner;

public class Problema045 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        while (n > 0) {
            n = n / 10;
            c += 1;
        }
        System.out.println();
        System.out.println("Cant. Digitos: " + c);
    }
}
