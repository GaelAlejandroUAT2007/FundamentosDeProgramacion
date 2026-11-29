import java.util.Scanner;

public class Problema041 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = 0;
        int s = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        i = 1;
        while (i <= n) {
            s = s + i;
            i = i + 1;
        }
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
