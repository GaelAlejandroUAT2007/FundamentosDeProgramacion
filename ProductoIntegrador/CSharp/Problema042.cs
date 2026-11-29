using System;
using System.Globalization;

class Problema042 {
    static void Main(string[] args) {
        int i = 0;
        int ni = 0;
        int nf = 0;
        int c = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        i = ni + 1;
        while (i < nf) {
            c +=1;
            i++;
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
