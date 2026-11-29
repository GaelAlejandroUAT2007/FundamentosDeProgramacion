import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema100 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int f = 0;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        f = Factorial(n);
        System.out.println();
        System.out.println("Factorial: " + f);
    }

    public static int Factorial(int num) {
        int i = 0;
        int f = 0;
        f = 1;
        for (i = 1; i<=num; i++) {
            f *= i;
        }
        return f;
    }
}
