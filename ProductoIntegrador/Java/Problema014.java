import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema014 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        if (n % 3 == 0 && n % 5 == 0) {
            r = "SI ES MULTIPLO DE 3 Y 5";
        }
        else {
            r = "NO ES MULTIPLO DE 3 Y 5";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
