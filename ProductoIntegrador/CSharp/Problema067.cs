using System;
using System.Globalization;

class Problema067 {
    static void Main(string[] args) {
        int n = 0;
        int f = 0;
        int i = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        f = 1;
        for (i = 1; i<=n; i++) {
            f *= i;
        }
        Console.WriteLine();
        Console.WriteLine("Factorial: " + f);
    }
}
