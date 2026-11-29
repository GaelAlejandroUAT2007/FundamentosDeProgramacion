import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema048 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0;
        int n1 = 0;
        int n2 = 0;
        int s1 = 0;
        int s2 = 0;
        String r = "";
        System.out.print("Numero 1: ");
        n1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n2 = Integer.parseInt(br.readLine().trim());
        i = 1;
        while (i <= n1 / 2) {
            if (n1 % i == 0) {
                s1 += i;
            }
            i++;
        }
        i = 1;
        while (i <= n2 / 2) {
            if (n2 % i == 0) {
                s2 += i;
            }
            i++;
        }
        if (n1 == s2 && n2 == s1) {
            r = "SON AMIGOS";
        }
        else {
            r = "NO SON AMIGOS";
        }
        System.out.println();
        System.out.println("Resultado: " + r);
    }
}
