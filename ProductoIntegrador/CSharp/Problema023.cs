using System;
using System.Globalization;

class Problema023 {
    static void Main(string[] args) {
        double a = 0.0;
        double b = 0.0;
        double x = 0.0;
        Console.Write("a: ");
        a = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("b: ");
        b = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        if (a != 0) {
            x = -b / a;
        }
        else {
            x = 0;
        }
        Console.WriteLine();
        Console.WriteLine("x: " + x);
    }
}
