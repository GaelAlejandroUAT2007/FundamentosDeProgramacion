import java.util.Scanner;

public class Problema086 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nom = "";
        int can = 0;
        System.out.print("Nombre: ");
        nom = sc.next();
        can = nom.length();
        System.out.println();
        System.out.println("Cantidad: " + can);
    }
}
