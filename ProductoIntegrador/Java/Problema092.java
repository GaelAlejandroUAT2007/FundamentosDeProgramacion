import java.util.Scanner;

public class Problema092 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String p = "";
        String t = "";
        String u = "";
        String n = "";
        String c = "";
        String l = "";
        System.out.print("Nombre: ");
        n = sc.next();
        p = n.substring(0, 0 + 1);
        t = n.substring(2, 2 + 1);
        u = n.substring(n.length()-1, n.length()-1 + 1);
        l = String.valueOf(n.length());
        c = p + t + u + l;
        System.out.println();
        System.out.println("Codigo: " + c);
    }
}
