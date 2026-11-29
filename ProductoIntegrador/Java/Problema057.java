import java.util.Scanner;

public class Problema057 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int ni = 0;
        int nf = 0;
        int c = 0;
        System.out.print("Num. Inicial: ");
        ni = sc.nextInt();
        System.out.print("Num. Final: ");
        nf = sc.nextInt();
        ni = ni + 1;
        nf = nf - 1;
        for (i = ni; i<=nf; i++) {
            c += 1;
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
