import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema017 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int r = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        if (!(n % 2 == 0)) {
            r = n * 2;
        }
        else {
            r = n * 3;
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
