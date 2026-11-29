import java.util.Scanner;

public class Problema087 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nom = "";
        String ape = "";
        String nomape = "";
        System.out.print("Nombre: ");
        nom = sc.next();
        System.out.print("Apellido: ");
        ape = sc.next();
        nomape = nom + ", " + ape;
        System.out.println();
        System.out.println("Nombre y Apellido: " + nomape);
    }
}
