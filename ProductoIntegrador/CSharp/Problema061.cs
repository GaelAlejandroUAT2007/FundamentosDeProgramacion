using System;
using System.Globalization;

class Problema061 {
    static void Main(string[] args) {
        int i = 0;
        int n = 0;
        int c = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        for (i = 1; i<= n; i++) {
            c = c + (2 * i - 1);
        }
        Console.WriteLine();
        Console.WriteLine("Cuadrado: " + c);
    }
}
