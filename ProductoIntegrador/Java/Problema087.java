import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema087 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String nom = "";
        String ape = "";
        String nomape = "";
        System.out.print("Nombre: ");
        nom = br.readLine().trim();
        System.out.print("Apellido: ");
        ape = br.readLine().trim();
        nomape = nom + ", " + ape;
        System.out.println();
        System.out.println("Nombre y Apellido: " + nomape);
    }
}
