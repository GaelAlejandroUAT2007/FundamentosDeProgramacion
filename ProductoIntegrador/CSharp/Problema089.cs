using System;
using System.Globalization;

class Problema089 {
    static void Main(string[] args) {
        char l = ' ';
        string r = "";
        Console.Write("Letra: ");
        l = Console.ReadLine().Trim()[0];
        l = char.ToUpper(l);
        if (l == 'A') {
            r = "ES VOCAL";
        }
        else if (l == 'E') {
            r = "ES VOCAL";
        }
        else if (l == 'I') {
            r = "ES VOCAL";
        }
        else if (l == 'O') {
            r = "ES VOCAL";
        }
        else if (l == 'U') {
            r = "ES VOCAL";
        }
        else {
            r = "NO ES VOCAL";
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
    }
}
