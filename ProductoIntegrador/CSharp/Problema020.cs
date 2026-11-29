using System;
using System.Globalization;

class Problema020 {
    static void Main(string[] args) {
        const double D1 = 0.1;
        const double D2 = 0.2;
        const double D3 = 0.3;
        const double IGV = 0.19;
        double c = 0.0;
        double m_d = 0.0;
        double m_igv = 0.0;
        double p = 0.0;
        Console.Write("Consumo: ");
        c = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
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
        Console.WriteLine();
        Console.WriteLine("Monto descuento: " + m_d);
        Console.WriteLine("Impuesto IGV: " + m_igv);
        Console.WriteLine("Importe a pagar: " + p);
    }
}
