import java.util.Scanner;

public class Problema016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = 0;
        int n2 = 0;
        int n3 = 0;
        int m = 0;
        System.out.print("Numero 1: ");
        n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        n2 = sc.nextInt();
        System.out.print("Numero 3: ");
        n3 = sc.nextInt();
        if (n1 > n2) {
            if (n1 > n3) {
                m = n1;
            }
            else {
                m = n3;
            }
        }
        else {
            if (n2 > n3) {
                m = n2;
            }
            else {
                m = n3;
            }
        }
        System.out.println();
        System.out.println("Mayor: " + m);
    }
}
