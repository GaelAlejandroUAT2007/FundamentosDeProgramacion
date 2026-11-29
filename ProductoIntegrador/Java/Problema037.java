import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema037 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d1 = 0;
        int d2 = 0;
        int d3 = 0;
        String p = "";
        System.out.print("Dado 1: ");
        d1 = Integer.parseInt(br.readLine().trim());
        System.out.print("Dado 2: ");
        d2 = Integer.parseInt(br.readLine().trim());
        System.out.print("Dado 3: ");
        d3 = Integer.parseInt(br.readLine().trim());
        if (d1 == 6 && d2 == 6 && d3 == 6) {
            p = "ORO";
        }
        else if (d1 == 6 && d2 == 6 || d1 == 6 && d3 == 6 || d2 == 6 && d3 == 6) {
            p = "PLATA";
        }
        else if (d1 == 6 || d2 == 6 || d3 == 6) {
            p = "BRONCE";
        }
        else {
            p = "PERDIO";
        }
        System.out.println();
        System.out.println("Premio: " + p);
    }
}
