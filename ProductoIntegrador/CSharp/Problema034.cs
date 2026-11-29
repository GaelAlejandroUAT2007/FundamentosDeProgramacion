using System;
using System.Globalization;

class Problema034 {
    static void Main(string[] args) {
        char c = ' ';
        char n = ' ';
        int mp = 0;
        Console.Write("Colegio: ");
        c = Console.ReadLine().Trim()[0];
        Console.Write("Nivel: ");
        n = Console.ReadLine().Trim()[0];
        if (c == 'N') {
            if (n == 'A') {
                mp = 300;
            }
            else if (n == 'B') {
                mp = 200;
            }
            else if (n == 'C') {
                mp = 100;
            }
        }
        else if (c == 'P') {
            if (n == 'A') {
                mp = 400;
            }
            else if (n == 'B') {
                mp = 300;
            }
            else if (n == 'C') {
                mp = 200;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Monto a pagar: " + mp);
    }
}
