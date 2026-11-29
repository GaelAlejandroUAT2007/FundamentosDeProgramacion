using System;
using System.Globalization;

class Problema008 {
    static void Main(string[] args) {
        double c = 0.0;
        double r = 0.0;
        double t = 0.0;
        double i = 0.0;
        double m = 0.0;
        Console.Write("Capital: ");
        c = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("Tasa de interes: ");
        r = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("Tiempo: ");
        t = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        m = Math.Pow((1 + r / 100), t) * c;
        i = m - c;
        Console.WriteLine();
        Console.WriteLine("Interes: " + i);
        Console.WriteLine("Monto: " + m);
    }
}
