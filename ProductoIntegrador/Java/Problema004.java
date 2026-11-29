import java.util.Scanner;

public class Problema004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int n = 0;
        int p = 0;
        System.out.print("a: ");
        a = sc.nextInt();
        System.out.print("n: ");
        n = sc.nextInt();
        p = (int) Math.pow((double) a,(double) n);
        System.out.println();
        System.out.println("Potencia: " + p);
    }
}
