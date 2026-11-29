using System;
using System.Globalization;

class Problema043 {
    static void Main(string[] args) {
        int i = 0;
        int ni = 0;
        int nf = 0;
        int cp = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        i = ni + 1;
        while (i < nf) {
            if (i % 2 == 0) {
                cp += 1;
            }
            i++;
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Pares: " + cp);
    }
}
