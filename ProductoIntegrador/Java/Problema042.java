import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema042 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int ni = 0;
        int nf = 0;
        int c = 0;
        System.out.print("Num. Inicial: ");
        ni = Integer.parseInt(br.readLine().trim());
        System.out.print("Num. Final: ");
        nf = Integer.parseInt(br.readLine().trim());
        i = ni + 1;
        while (i < nf) {
            c +=1;
            i++;
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
