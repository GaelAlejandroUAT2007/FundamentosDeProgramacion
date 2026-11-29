using System;
using System.Globalization;

class Problema001 {
    static void Main(string[] args) {
        int n1 = 0;
        int n2 = 0;
        int s = 0;
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        s = n1 + n2;
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }
}
