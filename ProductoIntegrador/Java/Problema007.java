import java.util.Scanner;

public class Problema007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int s = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        s = (n * (n + 1)) / 2;
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
