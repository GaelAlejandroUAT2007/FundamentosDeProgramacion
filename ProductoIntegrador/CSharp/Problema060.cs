using System;
using System.Globalization;

class Problema060 {
    static void Main(string[] args) {
        int i = 0;
        int n = 0;
        int sp = 0;
        int si = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        for (i = 1; i <= n; i += 2) {
            si += i;
        }
        for (i = 2; i <= n; i += 2) {
            sp += i;
        }
        Console.WriteLine();
        Console.WriteLine("Suma pares: " + sp);
        Console.WriteLine("Suma impares: " + si);
    }
}
