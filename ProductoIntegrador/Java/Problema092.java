import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema092 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String p = "";
        String t = "";
        String u = "";
        String n = "";
        String c = "";
        String l = "";
        System.out.print("Nombre: ");
        n = br.readLine().trim();
        p = n.substring(0, 0 + 1);
        t = n.substring(2, 2 + 1);
        u = n.substring(n.length()-1, n.length()-1 + 1);
        l = String.valueOf(n.length());
        c = p + t + u + l;
        System.out.println();
        System.out.println("Codigo: " + c);
    }
}
