import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema029 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char l = ' ';
        String r = "";
        System.out.print("Letra: ");
        l = br.readLine().trim().charAt(0);
        if (l == 'a' || l == 'A') {
            r = "ES VOCAL";
        }
        else if (l == 'e' || l == 'E') {
            r = "ES VOCAL";
        }
        else if (l == 'i' || l == 'I') {
            r = "ES VOCAL";
        }
        else if (l == 'o' || l == 'O') {
            r = "ES VOCAL";
        }
        else if (l == 'u' || l == 'U') {
            r = "ES VOCAL";
        }
        else {
            r = "NO ES VOCAL";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
