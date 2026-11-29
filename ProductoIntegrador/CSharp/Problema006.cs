using System;
using System.Globalization;

class Problema006 {
    static void Main(string[] args) {
        int n = 0;
        int ni = 0;
        int r = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        r = n % 10;
        n = n / 10;
        ni = r * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;
        ni = ni + n;
        Console.WriteLine();
        Console.WriteLine("Inverso: " + ni);
    }
}
