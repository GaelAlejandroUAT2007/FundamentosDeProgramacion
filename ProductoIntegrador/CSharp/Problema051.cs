using System;
using System.Globalization;

class Problema051 {
    static void Main(string[] args) {
        int n = 0;
        int d = 0;
        int c = 0;
        int r = 0;
        Console.Write("Numerador: ");
        n = int.Parse(Console.ReadLine().Trim());
        Console.Write("Denominador: ");
        d = int.Parse(Console.ReadLine().Trim());
        while (n >= d) {
            n -= d;
            c++;
        }
        r = n;
        Console.WriteLine();
        Console.WriteLine("Cociente: " + c);
        Console.WriteLine("Residuo: " + r);
    }
}
