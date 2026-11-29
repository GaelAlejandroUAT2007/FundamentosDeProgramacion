using System;
using System.Globalization;

class Problema046 {
    static void Main(string[] args) {
        int i = 0;
        int d = 0;
        int c = 0;
        int n = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        while (n > 0) {
            d = n % 10;
            if (d % 2 == 0) {
                c += 1;
            }
            n /= 10;
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Digito pares: " + c);
    }
}
