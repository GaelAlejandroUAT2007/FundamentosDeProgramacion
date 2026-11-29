using System;
using System.Globalization;

class Problema058 {
    static void Main(string[] args) {
        int i = 0;
        int ni = 0;
        int nf = 0;
        int cp = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        ni = ni + 1;
        nf = nf - 1;
        for (i = ni; i <= nf; i++) {
            if (i % 2 == 0) {
                cp += 1;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Pares: " + cp);
    }
}
