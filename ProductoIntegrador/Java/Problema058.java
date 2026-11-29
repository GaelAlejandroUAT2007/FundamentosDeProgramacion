import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema058 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int ni = 0;
        int nf = 0;
        int cp = 0;
        System.out.print("Num. Inicial: ");
        ni = Integer.parseInt(br.readLine().trim());
        System.out.print("Num. Final: ");
        nf = Integer.parseInt(br.readLine().trim());
        ni = ni + 1;
        nf = nf - 1;
        for (i = ni; i <= nf; i++) {
            if (i % 2 == 0) {
                cp += 1;
            }
        }
        System.out.println();
        System.out.println("Cant. Pares: " + cp);
    }
}
