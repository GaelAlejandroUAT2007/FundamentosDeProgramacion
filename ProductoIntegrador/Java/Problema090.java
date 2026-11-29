import java.util.Scanner;

public class Problema090 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = ' ';
        String r = "";
        int a = 0;
        System.out.print("Caracter: ");
        c = sc.next().charAt(0);
        a = (int) Character.toUpperCase(c);
        if (a >= 48 && a <= 57) {
            r = "ES NUMERO";
        }
        else if (a >= 65 && a <= 90) {
            r = "ES LETRA";
        }
        else {
            r = "ES SIMBOLO";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
