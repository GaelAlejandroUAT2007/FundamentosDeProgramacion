import java.util.Scanner;

public class Problema044 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        i = 1;
        while (i <= n) {
            if (i % 5 == 0) {
                c += 1;
            }
            i++;
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
