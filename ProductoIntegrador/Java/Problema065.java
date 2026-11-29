import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema065 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int ni = 0;
        int nf = 0;
        int cp = 0;
        int cn = 0;
        int i = 0;
        System.out.print("Num. Inicial: ");
        ni = Integer.parseInt(br.readLine().trim());
        System.out.print("Num. Final: ");
        nf = Integer.parseInt(br.readLine().trim());
        for (i = ni; i <= nf; i++) {
            if (i != 0) {
                if (i < 0) {
                    cn += 1;
                }
                else {
                    cp += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cant. Positivo: " + cp);
        System.out.println("Cant. Negativo: " + cn);
    }
}
