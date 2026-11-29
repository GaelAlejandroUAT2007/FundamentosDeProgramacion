import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema093 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String f = "";
        String l = "";
        int c = 0;
        int i = 0;
        System.out.print("Frase: ");
        f = br.readLine();
        System.out.print("Letra: ");
        l = br.readLine().trim();
        for (i = 0;i<=f.length()-1;i++) {
            if (Character.toUpperCase(f.charAt(i))==Character.toUpperCase(l.charAt(0))) {
                c++;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
