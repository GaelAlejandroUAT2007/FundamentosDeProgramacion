using System;
using System.Globalization;

class Problema004 {
    static void Main(string[] args) {
        int a = 0;
        int n = 0;
        int p = 0;
        Console.Write("a: ");
        a = int.Parse(Console.ReadLine().Trim());
        Console.Write("n: ");
        n = int.Parse(Console.ReadLine().Trim());
        p = (int) Math.Pow((double)a,(double)n);
        Console.WriteLine();
        Console.WriteLine("Potencia: " + p);
    }
}
