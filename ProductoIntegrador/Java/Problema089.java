import java.util.Scanner;

public class Problema089 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char l = ' ';
        String r = "";
        System.out.print("Letra: ");
        l = sc.next().charAt(0);
        l = Character.toUpperCase(l);
        if (l == 'A') {
            r = "ES VOCAL";
        }
        else if (l == 'E') {
            r = "ES VOCAL";
        }
        else if (l == 'I') {
            r = "ES VOCAL";
        }
        else if (l == 'O') {
            r = "ES VOCAL";
        }
        else if (l == 'U') {
            r = "ES VOCAL";
        }
        else {
            r = "NO ES VOCAL";
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
