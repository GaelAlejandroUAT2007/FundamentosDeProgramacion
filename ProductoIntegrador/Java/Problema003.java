import java.util.Scanner;

public class Problema003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double vv = 0.0;
        double igv = 0.0;
        double pv = 0.0;
        System.out.print("Valor de venta: ");
        vv = sc.nextDouble();
        igv = vv * 0.19;
        pv = vv + igv;
        System.out.println();
        System.out.println("IGV: " + igv);
        System.out.println("precio de venta: " + pv);
    }
}
