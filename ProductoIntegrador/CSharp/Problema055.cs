using System;
using System.Globalization;

class Problema055 {
    static void Main(string[] args) {
        int n = 0;
        int b = 0;
        int d = 0;
        int i = 0;
        int r = 0;
        Console.Write("Numero Base 10: ");
        n = int.Parse(Console.ReadLine().Trim());
        Console.Write("Convertir a base: ");
        b = int.Parse(Console.ReadLine().Trim());
        while (n > 0) {
            d = n % b;
            n /= b;
            i = i * 10 + d;
        }
        while (i > 0) {
            d = i % 10;
            i /= 10;
            r = r * 10 + d;
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
