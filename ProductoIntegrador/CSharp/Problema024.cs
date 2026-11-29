using System;
using System.Globalization;

class Problema024 {
    static void Main(string[] args) {
        double a = 0.0;
        double b = 0.0;
        double c = 0.0;
        double d = 0.0;
        double x1 = 0.0;
        double x2 = 0.0;
        Console.Write("a: ");
        a = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("b: ");
        b = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("c: ");
        c = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        d = Math.Pow(b , 2.0) - 4.0 * a * c;
        if (a != 0 && d >= 0) {
            x1 = (-b + Math.Pow(d, (1.0 / 2.0))) / (2.0 * a);
            x2 = (-b - Math.Pow(d, (1.0 / 2.0))) / (2.0 * a);
        }
        else {
            x1 = 0;
            x2 = 0;
        }
        Console.WriteLine();
        Console.WriteLine("x1: " + x1);
        Console.WriteLine("x2: " + x2);
    }
}
