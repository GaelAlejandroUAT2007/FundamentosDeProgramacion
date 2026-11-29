import java.util.Scanner;

public class Problema010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int HORA = 3600;
        final int MINUTO = 60;
        int t = 0;
        int h = 0;
        int m = 0;
        int s = 0;
        System.out.print("Tiempo en segundos: ");
        t = sc.nextInt();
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
