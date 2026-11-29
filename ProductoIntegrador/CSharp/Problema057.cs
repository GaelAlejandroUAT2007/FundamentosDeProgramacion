using System;
using System.Globalization;

class Problema057 {
    static void Main(string[] args) {
        int i = 0;
        int ni = 0;
        int nf = 0;
        int c = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        ni = ni + 1;
        nf = nf - 1;
        for (i = ni; i<=nf; i++) {
            c += 1;
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
