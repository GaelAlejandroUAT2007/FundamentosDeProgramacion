import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema025 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int h = 0;
        int m = 0;
        int s = 0;
        System.out.print("Hora: ");
        h = Integer.parseInt(br.readLine().trim());
        System.out.print("Minuto: ");
        m = Integer.parseInt(br.readLine().trim());
        System.out.print("Segundo: ");
        s = Integer.parseInt(br.readLine().trim());
        s += 1;
        if (s == 60) {
            s = 0;
            m += 1;
            if (m == 60) {
                m = 0;
                h += 1;
                if (h == 24) {
                    h = 0;
                }
            }
        }
        System.out.println();
        System.out.println("Hora: " + h);
        System.out.println("Minuto: " + m);
        System.out.println("Segundo: " + s);
    }
}
