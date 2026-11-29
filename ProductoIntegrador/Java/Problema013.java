import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema013 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char c = ' ';
        String r = "";
        System.out.print("Caracter: ");
        c = br.readLine().trim().charAt(0);
        r = "NO ES VOCAL";
        if (c == 'a'  || c == 'A') {
            r = "ES VOCAL";
        }
        if (c == 'e' || c == 'E') {
            r = "ES VOCAL";
        }
        if (c == 'i' || c == 'I') {
            r = "ES VOCAL";
        }
        if (c == 'o' || c == 'O') {
            r = "ES VOCAL";
        }
        if (c == 'u' || c == 'U') {
            r = "ES VOCAL";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
