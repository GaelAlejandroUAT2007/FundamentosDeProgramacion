import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema033 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int p = 0;
        String f = "";
        System.out.print("Puntaje: ");
        p = Integer.parseInt(br.readLine().trim());
        if (p >= 70 && p <= 79) {
            f = "CIENCIAS";
        }
        else if (p >= 80 && p <= 89) {
            f = "INDUSTRIAL";
        }
        else if (p >= 90 && p <= 99) {
            f = "ELECTRONICA";
        }
        else if (p >= 100) {
            f = "SISTEMAS";
        }
        else {
            f = "NINGUNA";
        }
        System.out.println();
        System.out.println("Facultad: " + f);
    }
}
