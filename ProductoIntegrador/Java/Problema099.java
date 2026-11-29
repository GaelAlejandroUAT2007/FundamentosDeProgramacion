import java.util.Scanner;

public class Problema099 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = sc.nextInt();
        c = CantidadDigitos(n);
        System.out.println();
        System.out.println("Cant. Digitos: " + c);
    }

    public static int CantidadDigitos(int num) {
        int c = 0;
        while (num > 0) {
            num = num / 10;
            c += 1;
        }
        return c;
    }
}
