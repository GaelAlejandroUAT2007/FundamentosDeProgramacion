using System;
using System.Globalization;

class Problema041 {
    static void Main(string[] args) {
        int i = 0;
        int n = 0;
        int s = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        i = 1;
        while (i <= n) {
            s = s + i;
            i = i + 1;
        }
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }
}
