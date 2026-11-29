using System;
using System.Globalization;

class Problema028 {
    static void Main(string[] args) {
        int n1 = 0;
        int n2 = 0;
        int r = 0;
        char op = ' ';
        Console.Write("Operacion: ");
        op = Console.ReadLine().Trim()[0];
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        if (op == '+') {
            r = n1 + n2;
        }
        else if (op == '-') {
            r = n1 - n2;
        }
        else if (op == '*') {
            r = n1 * n2;
        }
        else if (op == '/') {
            if (n2 != 0) {
                r = n1 / n2;
            }
            else {
                r = 0;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
