import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema024 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double a = 0.0;
        double b = 0.0;
        double c = 0.0;
        double d = 0.0;
        double x1 = 0.0;
        double x2 = 0.0;
        System.out.print("a: ");
        a = Double.parseDouble(br.readLine().trim());
        System.out.print("b: ");
        b = Double.parseDouble(br.readLine().trim());
        System.out.print("c: ");
        c = Double.parseDouble(br.readLine().trim());
        d = Math.pow(b , 2.0) - 4.0 * a * c;
        if (a != 0 && d >= 0) {
            x1 = (-b + Math.pow(d, (1.0 / 2.0))) / (2.0 * a);
            x2 = (-b - Math.pow(d, (1.0 / 2.0))) / (2.0 * a);
        }
        else {
            x1 = 0;
            x2 = 0;
        }
        System.out.println();
        System.out.println("x1: " + x1);
        System.out.println("x2: " + x2);
    }
}
