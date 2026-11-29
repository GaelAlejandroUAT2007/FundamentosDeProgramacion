import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema050 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = 0;
        int d = 0;
        int s = 0;
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        t = n;
        while (t > 0) {
            d = t % 10;
            t /= 10;
            s = (int)(s + Math.pow((double) d, 3.0));
        }
        if (n == s) {
            r = "CUBO PERFECTO";
        }
        else {
            r = "NO ES CUBO PERFECTO";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
