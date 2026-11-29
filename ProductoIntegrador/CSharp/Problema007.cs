using System;
using System.Globalization;

class Problema007 {
    static void Main(string[] args) {
        int n = 0;
        int s = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        s = (n * (n + 1)) / 2;
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }
}
