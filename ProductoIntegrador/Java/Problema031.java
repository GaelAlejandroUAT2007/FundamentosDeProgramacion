import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema031 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int p = 0;
        String c = "";
        System.out.print("Promedio: ");
        p = Integer.parseInt(br.readLine().trim());
        if (p >= 0 && p <= 5) {
            c = "PESIMO";
        }
        else if (p >= 6 && p <= 10) {
            c = "MALO";
        }
        else if (p >= 11 && p <= 14) {
            c = "REGULAR";
        }
        else if (p >= 15 && p <= 17) {
            c = "BUENO";
        }
        else if (p >= 18 && p <= 20) {
            c = "EXCELENTE";
        }
        System.out.println();
        System.out.println("Categoria: " + c);
    }
}
