import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema003 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double vv = 0.0;
        double igv = 0.0;
        double pv = 0.0;
        System.out.print("Valor de venta: ");
        vv = Double.parseDouble(br.readLine().trim());
        igv = vv * 0.19;
        pv = vv + igv;
        System.out.println();
        System.out.println("IGV: " + igv);
        System.out.println("precio de venta: " + pv);
    }
}
