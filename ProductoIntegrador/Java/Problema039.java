import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema039 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int d = 0;
        int m = 0;
        int a = 0;
        int dmax = 0;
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
        d = d + 1;
        if (d > dmax) {
            d = 1;
            m +=1;
            if (m == 13) {
                m = 1;
                a++;
            }
        }
        System.out.println();
        System.out.println("Dia: " + d);
        System.out.println("Mes: " + m);
        System.out.println("Año: " + a);
    }
}
