import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema045 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        while (n > 0) {
            n = n / 10;
            c += 1;
        }
        System.out.println();
        System.out.println("Cant. Digitos: " + c);
    }
}
