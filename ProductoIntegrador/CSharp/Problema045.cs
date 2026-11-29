using System;
using System.Globalization;

class Problema045 {
    static void Main(string[] args) {
        int n = 0;
        int c = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        while (n > 0) {
            n = n / 10;
            c += 1;
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Digitos: " + c);
    }
}
