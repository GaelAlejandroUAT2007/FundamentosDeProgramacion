import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema076 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int c = 0;
        int i = 0;
        int j = 0;
        int[] a = new int[4];
        int[] b = new int[4];
        System.out.print("Arreglo A  \n");
        System.out.print("========== \n");
        System.out.print("Numero 1: ");
        a[0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        a[1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 3: ");
        a[2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 4: ");
        a[3] = Integer.parseInt(br.readLine().trim());
        System.out.println();
        System.out.print("Arreglo B  \n");
        System.out.print("========== \n");
        System.out.print("Numero 1: ");
        b[0] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 2: ");
        b[1] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 3: ");
        b[2] = Integer.parseInt(br.readLine().trim());
        System.out.print("Numero 4: ");
        b[3] = Integer.parseInt(br.readLine().trim());
        for (i = 0;i <=3; i++) {
            for (j = 0; j <=3; j++) {
                if (a[i] == b[j]) {
                    c += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
    }
}
