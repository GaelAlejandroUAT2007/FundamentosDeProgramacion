using System;
using System.Globalization;

class Problema003 {
    static void Main(string[] args) {
        double vv = 0.0;
        double igv = 0.0;
        double pv = 0.0;
        Console.Write("Valor de venta: ");
        vv = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        igv = vv * 0.19;
        pv = vv + igv;
        Console.WriteLine();
        Console.WriteLine("IGV: " + igv);
        Console.WriteLine("precio de venta: " + pv);
    }
}
