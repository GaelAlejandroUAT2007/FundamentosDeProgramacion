import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema062 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int s = 0;
        int i = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        for (i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                s += i;
            }
        }
        if (n == s) {
            r = "PERFECTO";
        }
        else {
            r = "NO ES PERFECTO";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
