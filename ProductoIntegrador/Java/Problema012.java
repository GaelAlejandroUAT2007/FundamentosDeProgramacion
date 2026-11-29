import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema012 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        if (n > 0) {
            r = "POSITIVO";
        }
        if (n < 0) {
            r = "NEGATIVO";
        }
        if (n == 0) {
            r = "NEUTRO";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
