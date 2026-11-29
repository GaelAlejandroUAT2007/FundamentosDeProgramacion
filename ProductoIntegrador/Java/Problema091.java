import java.util.Scanner;

public class Problema091 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = "";
        String r = "";
        int c = 0;
        System.out.print("Nombre: ");
        n = sc.next();
        System.out.print("Cantidad: ");
        c = sc.nextInt();
        r = n.substring(0, 0 + c);
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
