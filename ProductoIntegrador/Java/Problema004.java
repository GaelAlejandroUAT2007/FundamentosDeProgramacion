import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema004 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a = 0;
        int n = 0;
        int p = 0;
        System.out.print("a: ");
        a = Integer.parseInt(br.readLine().trim());
        System.out.print("n: ");
        n = Integer.parseInt(br.readLine().trim());
        p = (int) Math.pow((double) a,(double) n);
        System.out.println();
        System.out.println("Potencia: " + p);
    }
}
