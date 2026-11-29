import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema067 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int f = 0;
        int i = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        f = 1;
        for (i = 1; i<=n; i++) {
            f *= i;
        }
        System.out.println();
        System.out.println("Factorial: " + f);
    }
}
