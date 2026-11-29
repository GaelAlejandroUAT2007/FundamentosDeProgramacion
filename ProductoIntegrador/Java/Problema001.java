import java.util.Scanner;

public class Problema001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = 0;
        int n2 = 0;
        int s = 0;
        System.out.print("Numero 1: ");
        n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        n2 = sc.nextInt();
        s = n1 + n2;
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
