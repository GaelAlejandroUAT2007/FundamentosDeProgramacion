using System;
using System.Globalization;

class Problema065 {
    static void Main(string[] args) {
        int ni = 0;
        int nf = 0;
        int cp = 0;
        int cn = 0;
        int i = 0;
        Console.Write("Num. Inicial: ");
        ni = int.Parse(Console.ReadLine().Trim());
        Console.Write("Num. Final: ");
        nf = int.Parse(Console.ReadLine().Trim());
        for (i = ni; i <= nf; i++) {
            if (i != 0) {
                if (i < 0) {
                    cn += 1;
                }
                else {
                    cp += 1;
                }
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Positivo: " + cp);
        Console.WriteLine("Cant. Negativo: " + cn);
    }
}
