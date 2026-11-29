import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema098 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        String[] rArr = new String[1];
        ParImpar(n, rArr);
        r = rArr[0];
        System.out.println();
        System.out.println("Resultado: " + r);
    }

    public static void ParImpar(int num, String[] res) {
        String r = "";
        if (num % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        res[0] = r;
    }
}
