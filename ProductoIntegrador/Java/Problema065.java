import java.util.Scanner;

public class Problema065 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ni = 0;
        int nf = 0;
        int cp = 0;
        int cn = 0;
        int i = 0;
        System.out.print("Num. Inicial: ");
        ni = sc.nextInt();
        System.out.print("Num. Final: ");
        nf = sc.nextInt();
        for (i = ni; i <= nf; i++) {
            if (i != 0) {
                if (i < 0) {
                    cn += 1;
                }
                else {
                    cp += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cant. Positivo: " + cp);
        System.out.println("Cant. Negativo: " + cn);
    }
}
