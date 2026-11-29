using System;
using System.Globalization;

class Problema090 {
    static void Main(string[] args) {
        char c = ' ';
        string r = "";
        int a = 0;
        Console.Write("Caracter: ");
        c = Console.ReadLine().Trim()[0];
        a = (int)char.ToUpper(c);
        if (a >= 48 && a <= 57) {
            r = "ES NUMERO";
        }
        else if (a >= 65 && a <= 90) {
            r = "ES LETRA";
        }
        else {
            r = "ES SIMBOLO";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
