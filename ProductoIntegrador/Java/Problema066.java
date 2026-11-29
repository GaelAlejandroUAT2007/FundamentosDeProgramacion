import java.util.Scanner;

public class Problema066 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ni = 0;
        int nf = 0;
        int nm = 0;
        int c = 0;
        int i = 0;
        System.out.print("Num. Inicial: ");
        ni = sc.nextInt();
        System.out.print("Num. Final: ");
        nf = sc.nextInt();
        System.out.print("Num. Multiplo: ");
        nm = sc.nextInt();
        for (i = ni; i<=nf; i++) {
            if (i % nm == 0) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
