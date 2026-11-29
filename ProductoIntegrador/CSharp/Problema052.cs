using System;
using System.Globalization;

class Problema052 {
    static void Main(string[] args) {
        int n = 0;
        int i = 0;
        int d = 0;
        int t = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        t = n;
        while (t > 0) {
            d = t % 10;
            t = t / 10;
            i = i * 10 + d;
        }
        if (n == i) {
            r = "ES CAPICUA";
        }
        else {
            r = "NO ES CAPICUA";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
