import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema018 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n1 = 0;
        int n2 = 0;
        int n3 = 0;
        int mayor = 0;
        int inter = 0;
        int menor = 0;
        System.out.print("Numero 1: ");
        n1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        n2 = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 3: ");
        n3 = Integer.parseInt(br.readLine().trim());
        if (n1 > n2 && n1 > n3) {
            mayor = n1;
        }
        else {
            if (n2 > n1 && n2 > n3) {
                mayor = n2;
            }
            else {
                mayor = n3;
            }
        }
        if (n1 < n2 && n1 < n3) {
            menor = n1;
        }
        else {
            if (n2 < n1 && n2 < n3) {
                menor = n2;
            }
            else {
                menor = n3;
            }
        }
        inter = (n1 + n2 + n3) - (mayor + menor);
        System.out.println();
        System.out.println("Mayor: " + mayor);
        System.out.println("Intermedio: " + inter);
        System.out.println("Menor : " + menor);
    }
}
