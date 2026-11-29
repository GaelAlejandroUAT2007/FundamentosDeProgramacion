using System;
using System.Globalization;

class Problema047 {
    static void Main(string[] args) {
        int d = 0;
        int m = 0;
        int n = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        while (n > 0) {
            d = n % 10;
            if (d > m) {
                m = d;
            }
            n /= 10;
        }
        Console.WriteLine();
        Console.WriteLine("Digito mayor: " + m);
    }
}
