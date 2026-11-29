using System;
using System.Globalization;

class Problema017 {
    static void Main(string[] args) {
        int n = 0;
        int r = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        if (!(n % 2 == 0)) {
            r = n * 2;
        }
        else {
            r = n * 3;
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
