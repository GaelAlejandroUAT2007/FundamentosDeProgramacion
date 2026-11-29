using System;
using System.Globalization;

class Problema066 {
    static void Main(string[] args) {
        int ni = 0;
        int nf = 0;
        int nm = 0;
        int c = 0;
        int i = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Multiplo: ");
        nm = int.Parse(Console.ReadLine().Trim());
        for (i = ni; i<=nf; i++) {
            if (i % nm == 0) {
                c += 1;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
