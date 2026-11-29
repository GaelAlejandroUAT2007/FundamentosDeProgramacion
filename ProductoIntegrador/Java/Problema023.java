import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema023 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double a = 0.0;
        double b = 0.0;
        double x = 0.0;
        System.out.print("a: ");
        a = Double.parseDouble(br.readLine().trim());
        System.out.print("b: ");
        b = Double.parseDouble(br.readLine().trim());
        if (a != 0) {
            x = -b / a;
        }
        else {
            x = 0;
        }
        System.out.println();
        System.out.println("x: " + x);
    }
}
