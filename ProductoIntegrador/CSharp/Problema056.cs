using System;
using System.Globalization;

class Problema056 {
    static void Main(string[] args) {
        int i = 0;
        int n = 0;
        int s = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        for (i = 1; i<=n; i++) {
            s = s + i;
        }
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }
}
