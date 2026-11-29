import java.util.Scanner;

public class Problema058 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int ni = 0;
        int nf = 0;
        int cp = 0;
        System.out.print("Num. Inicial: ");
        ni = sc.nextInt();
        System.out.print("Num. Final: ");
        nf = sc.nextInt();
        ni = ni + 1;
        nf = nf - 1;
        for (i = ni; i <= nf; i++) {
            if (i % 2 == 0) {
                cp += 1;
            }
        }
        System.out.println();
        System.out.println("Cant. Pares: " + cp);
    }
}
