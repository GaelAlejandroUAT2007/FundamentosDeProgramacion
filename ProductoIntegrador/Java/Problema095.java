import java.util.Scanner;

public class Problema095 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String f1 = "";
        String f2 = "";
        String c = "";
        int i = 0;
        System.out.print("Frase: ");
        f1 = sc.nextLine();
        for (i = 0; i<=f1.length()-1; i++) {
            c = f1.substring(i, i + 1);
            if (c.equals(" ")) {
                c = "*";
            }
            f2 += c;
        }
        System.out.println();
        System.out.println("Frase encriptada: " + f2);
    }
}
