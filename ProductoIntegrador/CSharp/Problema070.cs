using System;
using System.Globalization;

class Problema070 {
    static void Main(string[] args) {
        int n = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        Console.Write("Divisor: ");
        d = int.Parse(Console.ReadLine().Trim());
        for (i = n - 1; i >= 1; i-=1) {
            if (i % d == 0) {
                r = i;
                break;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
    }
}
