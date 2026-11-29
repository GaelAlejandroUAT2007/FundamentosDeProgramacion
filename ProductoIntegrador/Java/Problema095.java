import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema095 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String f1 = "";
        String f2 = "";
        String c = "";
        int i = 0;
        System.out.print("Frase: ");
        f1 = br.readLine();
        for (i = 0; i<=f1.length()-1; i++) {
            c = f1.substring(i, i + 1);
            if (c.equals(" ")) {
                c = "*";
            }
            f2 += c;
        }
        System.out.println();
        System.out.println("Frase encriptada: " + f2);
    }
}
