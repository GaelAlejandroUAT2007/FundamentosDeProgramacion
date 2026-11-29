import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema052 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int i = 0;
        int d = 0;
        int t = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        t = n;
        while (t > 0) {
            d = t % 10;
            t = t / 10;
            i = i * 10 + d;
        }
        if (n == i) {
            r = "ES CAPICUA";
        }
        else {
            r = "NO ES CAPICUA";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
