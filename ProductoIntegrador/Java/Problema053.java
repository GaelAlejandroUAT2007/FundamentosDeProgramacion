import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema053 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int i = 0;
        boolean flag = false;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        flag = true;
        i = 2;
        while (i <= n / 2) {
            if (n % i == 0) {
                flag = false;
                break;
            }
            i++;
        }
        if (flag) {
            r = "ES PRIMO";
        }
        else {
            r = "NO ES PRIMO";
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
