import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema020 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final double D1 = 0.1;
        final double D2 = 0.2;
        final double D3 = 0.3;
        final double IGV = 0.19;
        double c = 0.0;
        double m_d = 0.0;
        double m_igv = 0.0;
        double p = 0.0;
        System.out.print("Consumo: ");
        c = Double.parseDouble(br.readLine().trim());
        if (c > 200) {
            m_d = c * D3;
        }
        else {
            if (c > 100) {
                m_d = c * D2;
            }
            else {
                m_d = c * D1;
            }
        }
        m_igv = (c - m_d) * IGV;
        p = c - m_d + m_igv;
        System.out.println();
        System.out.println("Monto descuento: " + m_d);
        System.out.println("Impuesto IGV: " + m_igv);
        System.out.println("Importe a pagar: " + p);
    }
}
