using System;
using System.Globalization;

class Problema044 {
    static void Main(string[] args) {
        int i = 0;
        int n = 0;
        int c = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        i = 1;
        while (i <= n) {
            if (i % 5 == 0) {
                c += 1;
            }
            i++;
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
