import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema069 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int c = 0;
        int i = 0;
        int j = 0;
        boolean flag = false;
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        for (i = 2; i<=n; i++) {
            flag = true;
            for (j = 2; j <= i / 2; j ++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
                flag = true;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
