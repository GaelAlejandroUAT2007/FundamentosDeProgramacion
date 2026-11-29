import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema086 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String nom = "";
        int can = 0;
        System.out.print("Nombre: ");
        nom = br.readLine().trim();
        can = nom.length();
        System.out.println();
        System.out.println("Cantidad: " + can);
    }
}
