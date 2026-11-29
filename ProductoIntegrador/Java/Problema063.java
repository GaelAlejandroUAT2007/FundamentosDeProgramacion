import java.util.Scanner;

public class Problema063 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n1 = 0;
        int n2 = 0;
        int s1 = 0;
        int s2 = 0;
        String r = "";
        System.out.print("Numero 1: ");
        n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        n2 = sc.nextInt();
        for (i = 1; i <= n1/2; i++) {
            if (n1 % i == 0) {
                s1 += i;
            }
        }
        for (i = 1; i <= n2/2; i++) {
            if (n2 % i == 0) {
                s2 += i;
            }
        }
        if (n1 == s2 && n2 == s1) {
            r = "SON AMIGOS";
        }
        else {
            r = "NO SON AMIGOS";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
