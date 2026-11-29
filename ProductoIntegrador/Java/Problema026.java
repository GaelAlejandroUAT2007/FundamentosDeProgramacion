import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema026 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = 0;
        String e = "";
        System.out.print("Numero: ");
        n = Integer.parseInt(br.readLine().trim());
        switch(n) {
          case 1:
            e = "VERANO";
            break;
          case 2:
            e = "OTOÑO";
            break;
          case 3:
            e = "INVIERNO";
            break;
          case 4:
            e = "PRIMAVERA";
            break;
        }
        System.out.println();
        System.out.println("Estacion: " + e);
    }
}
