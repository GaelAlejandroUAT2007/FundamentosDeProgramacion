import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema041 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int n = 0;
        int s = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        i = 1;
        while (i <= n) {
            s = s + i;
            i = i + 1;
        }
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
