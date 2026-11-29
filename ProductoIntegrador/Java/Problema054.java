import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema054 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        int b = 0;
        int d = 0;
        boolean flag = false;
        String r = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        System.out.print("Base: ");
        b = Integer.parseInt(br.readLine().trim());
        flag = true;
        while (n > 0) {
            d = n % 10;
            n /= 10;
            if (d >= b) {
                flag = false;
                break;
            }
        }
        if (flag) {
            r = "BASE CORRECTA";
        }
        else {
            r = "BASE INCORRECTA";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
