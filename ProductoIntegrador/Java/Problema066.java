import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema066 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int ni = 0;
        int nf = 0;
        int nm = 0;
        int c = 0;
        int i = 0;
        System.out.print("Num. Inicial: ");
        ni = Integer.parseInt(br.readLine().trim());
        System.out.print("Num. Final: ");
        nf = Integer.parseInt(br.readLine().trim());
        System.out.print("Num. Multiplo: ");
        nm = Integer.parseInt(br.readLine().trim());
        for (i = ni; i<=nf; i++) {
            if (i % nm == 0) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
