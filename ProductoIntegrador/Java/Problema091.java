import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema091 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String n = "";
        String r = "";
        int c = 0;
        System.out.print("Nombre: ");
        n = br.readLine().trim();
        System.out.print("Cantidad: ");
        c = Integer.parseInt(br.readLine().trim());
        r = n.substring(0, 0 + c);
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
