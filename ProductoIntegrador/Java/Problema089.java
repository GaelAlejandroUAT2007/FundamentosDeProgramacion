import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema089 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char l = ' ';
        String r = "";
        System.out.print("Letra: ");
        l = br.readLine().trim().charAt(0);
        l = Character.toUpperCase(l);
        if (l == 'A') {
            r = "ES VOCAL";
        }
        else if (l == 'E') {
            r = "ES VOCAL";
        }
        else if (l == 'I') {
            r = "ES VOCAL";
        }
        else if (l == 'O') {
            r = "ES VOCAL";
        }
        else if (l == 'U') {
            r = "ES VOCAL";
        }
        else {
            r = "NO ES VOCAL";
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
