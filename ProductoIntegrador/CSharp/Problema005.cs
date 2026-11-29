using System;
using System.Globalization;

class Problema005 {
    static void Main(string[] args) {
        int a = 0;
        int n = 0;
        int r = 0;
        Console.Write("a: ");
        a = int.Parse(Console.ReadLine().Trim());
        Console.Write("n: ");
        n = int.Parse(Console.ReadLine().Trim());
        r = (int) Math.Pow(a,(1.0/n));
        Console.WriteLine();
        Console.WriteLine("Radicacion: " + r);
    }
}
