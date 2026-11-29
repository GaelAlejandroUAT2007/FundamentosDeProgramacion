using System;
using System.Globalization;

class Problema009 {
    static void Main(string[] args) {
        const double PI = 3.14159;
        double a = 0.0;
        double r = 0.0;
        Console.Write("Radio: ");
        r = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        a = PI * Math.Pow(r , 2);
        Console.WriteLine();
        Console.WriteLine("Area: " + a);
    }
}
