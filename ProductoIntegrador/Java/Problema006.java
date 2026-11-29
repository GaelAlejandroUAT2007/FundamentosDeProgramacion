import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema006 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int ni = 0;
        int r = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        r = n % 10;
        n = n / 10;
        ni = r * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        ni = ni + n;
        System.out.println();
        System.out.println("Inverso: " + ni);
    }
}
