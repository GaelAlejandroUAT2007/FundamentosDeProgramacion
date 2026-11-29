using System;
using System.Globalization;

class Problema064 {
    static void Main(string[] args) {
        double n = 0.0;
        double i = 0.0;
        double s = 0;
        Console.Write("Numero: ");
        n = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        for (i = 1; i <= n - 1; i++) {
            s = s + (i / (i + 1));
        }
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }
}
