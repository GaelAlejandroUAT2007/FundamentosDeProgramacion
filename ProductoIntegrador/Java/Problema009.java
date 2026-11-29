import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema009 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final double PI = 3.14159;
        double a = 0.0;
        double r = 0.0;
        System.out.print("Radio: ");
        r = Double.parseDouble(br.readLine().trim());
        a = PI * Math.pow(r , 2);
        System.out.println();
        System.out.println("Area: " + a);
    }
}
