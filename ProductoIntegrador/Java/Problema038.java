import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema038 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int m = 0;
        int a = 0;
        int dmax = 0;
        String r = "";
        System.out.print("Dia: ");
        d = Integer.parseInt(br.readLine().trim());
        System.out.print("Mes: ");
        m = Integer.parseInt(br.readLine().trim());
        System.out.print("Año: ");
        a = Integer.parseInt(br.readLine().trim());
        switch(m) {
          case 1:
          case 3:
          case 5:
          case 7:
          case 8:
          case 10:
          case 12:
            dmax = 31;
            break;
          case 4:
          case 6:
          case 9:
          case 11:
            dmax = 30;
            break;
          case 2:
            if (a % 4 == 0 && (!(a % 100 == 0) || a % 400 == 0)) {
                dmax = 29;
            }
            else {
                dmax = 28;
            }
        }
        if ((d > 0 && d <= dmax) && (m > 0 && m < 13) && a > 0) {
            r = "CORRECTO";
        }
        else {
            r = "INCORRECTO";
        }
        System.out.println();
        System.out.println("Respuesta: " + r);
    }
}
