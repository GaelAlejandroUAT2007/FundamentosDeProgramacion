import java.util.Scanner;

public class Problema005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int n = 0;
        int r = 0;
        System.out.print("a: ");
        a = sc.nextInt();
        System.out.print("n: ");
        n = sc.nextInt();
        r = (int) Math.pow(a,(1.0/n));
        System.out.println();
        System.out.println("Radicacion: " + r);
    }
}
