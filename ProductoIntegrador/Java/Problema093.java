import java.util.Scanner;

public class Problema093 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String f = "";
        String l = "";
        int c = 0;
        int i = 0;
        System.out.print("Frase: ");
        f = sc.nextLine();
        System.out.print("Letra: ");
        l = sc.next();
        for (i = 0;i<=f.length()-1;i++) {
            if (Character.toUpperCase(f.charAt(i))==Character.toUpperCase(l.charAt(0))) {
                c++;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
