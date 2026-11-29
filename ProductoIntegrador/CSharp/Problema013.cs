using System;
using System.Globalization;

class Problema013 {
    static void Main(string[] args) {
        char c = ' ';
        string r = "";
        Console.Write("Caracter: ");
        c = Console.ReadLine().Trim()[0];
        r = "NO ES VOCAL";
        if (c == 'a'  || c == 'A') {
            r = "ES VOCAL";
        }
        if (c == 'e' || c == 'E') {
            r = "ES VOCAL";
        }
        if (c == 'i' || c == 'I') {
            r = "ES VOCAL";
        }
        if (c == 'o' || c == 'O') {
            r = "ES VOCAL";
        }
        if (c == 'u' || c == 'U') {
            r = "ES VOCAL";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
