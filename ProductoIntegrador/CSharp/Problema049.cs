using System;
using System.Globalization;

class Problema049 {
    static void Main(string[] args) {
        int d = 0;
        int n = 0;
        int i = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        while (n > 0) {
            d = n % 10;
            n = n / 10;
            i = i * 10 + d;
        }
        Console.WriteLine();
        Console.WriteLine("Inverso: " + i);
    }
}
