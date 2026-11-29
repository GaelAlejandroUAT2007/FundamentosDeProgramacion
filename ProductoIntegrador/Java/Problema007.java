import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema007 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int s = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        s = (n * (n + 1)) / 2;
        System.out.println();
        System.out.println("Suma: " + s);
    }
}
