import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema010 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final int HORA = 3600;
        final int MINUTO = 60;
        int t = 0;
        int h = 0;
        int m = 0;
        int s = 0;
        System.out.print("Tiempo en segundos: ");
        t = Integer.parseInt(br.readLine().trim());
        h = t / HORA;
        t = t % HORA;
        m = t / MINUTO;
        s = t % MINUTO;
        System.out.println();
        System.out.println("Hora: " + h);
        System.out.println("Minuto: " + m);
        System.out.println("Segundo: " + s);
    }
}
