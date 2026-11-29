using System;
using System.Globalization;

class Problema062 {
    static void Main(string[] args) {
        int n = 0;
        int s = 0;
        int i = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        for (i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                s += i;
            }
        }
        if (n == s) {
            r = "PERFECTO";
        }
        else {
            r = "NO ES PERFECTO";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
