import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema032 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int m = 0;
        String e = "";
        System.out.print("Dia: ");
        d = Integer.parseInt(br.readLine().trim());
        System.out.print("Mes: ");
        m = Integer.parseInt(br.readLine().trim());
        switch(m) {
          case 1:
          case 2:
          case 3:
            e = "VERANO";
            if (m == 3 && d > 20) {
                e = "OTOÑO";
            }
            break;
          case 4:
          case 5:
          case 6:
            e = "OTOÑO";
            if (m == 6 && d > 21) {
                e = "INVIERNO";
            }
            break;
          case 7:
          case 8:
          case 9:
            e = "INVIERNO";
            if (m == 9 && d > 22) {
                e = "PRIMAVERA";
            }
            break;
          case 10:
          case 11:
          case 12:
            e = "PRIMAVERA";
            if (m == 12 && d > 20) {
                e = "VERANO";
            }
            break;
        }
        System.out.println();
        System.out.println("Estacion: " + e);
    }
}
