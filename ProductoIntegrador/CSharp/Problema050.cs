using System;
using System.Globalization;

class Problema050 {
    static void Main(string[] args) {
        int t = 0;
        int d = 0;
        int s = 0;
        int n = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        t = n;
        while (t > 0) {
            d = t % 10;
            t /= 10;
            s = (int)(s + Math.Pow((double)d, 3.0));
        }
        if (n == s) {
            r = "CUBO PERFECTO";
        }
        else {
            r = "NO ES CUBO PERFECTO";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
