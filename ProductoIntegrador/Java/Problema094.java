import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema094 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String f1 = "";
        String f2 = "";
        String t = "";
        int i = 0;
        int p = 0;
        System.out.print("Frase: ");
        f1 = br.readLine();
        p = 0;
        for (i = 0; i<f1.length(); i++) {
            if (f1.substring(i, i + 1).equals(" ")) {
                t = f1.substring(p, p + i-p);
                p = i + 1;
                f2 = f2 + t;
            }
        }
        t = f1.substring(p, p + i-p);
        f2 = f2 + t;
        System.out.println();
        System.out.println("Frase sin espacios: " + f2);
    }
}
