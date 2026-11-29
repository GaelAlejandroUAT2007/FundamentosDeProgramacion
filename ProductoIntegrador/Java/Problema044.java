import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema044 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int n = 0;
        int c = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        i = 1;
        while (i <= n) {
            if (i % 5 == 0) {
                c += 1;
            }
            i++;
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
