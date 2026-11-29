import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema022 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final double DESC_G = 0.15;
        final double DESC_A = 0.2;
        final double REC_G = 0.1;
        final double REC_A = 0.05;
        double mc = 0.0;
        double m = 0.0;
        double tp = 0.0;
        char tc = ' ';
        char fp = ' ';
        String r = "";
        System.out.print("Monto de compra: ");
        mc = Double.parseDouble(br.readLine().trim());
        System.out.print("Tipo de cliente: ");
        tc = br.readLine().trim().charAt(0);
        System.out.print("Forma de pago: ");
        fp = br.readLine().trim().charAt(0);
        if (tc == 'G') {
            if (fp == 'C') {
                m = mc * DESC_G;
                tp = mc - m;
                r = "DESCUENTO 15%";
            }
            else {
                m = mc * REC_G;
                tp = mc + m;
                r = "RECARGO 10%";
            }
        }
        else {
            if (fp == 'C') {
                m = mc * DESC_A;
                tp = mc - m;
                r = "DESCUENTO 20%";
            }
            else {
                m = mc * REC_A;
                tp = mc + m;
                r = "RECARGO 5%";
            }
        }
        System.out.println();
        System.out.println(r + ": " + m);
        System.out.println("Total a pagar: " + tp);
    }
}
