import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema015 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        if (n % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
