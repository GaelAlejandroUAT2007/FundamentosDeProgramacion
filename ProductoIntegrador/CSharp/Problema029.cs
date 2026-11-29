using System;
using System.Globalization;

class Problema029 {
    static void Main(string[] args) {
        char l = ' ';
        string r = "";
        Console.Write("Letra: ");
        l = Console.ReadLine().Trim()[0];
        if (l == 'a' || l == 'A') {
            r = "ES VOCAL";
        }
        else if (l == 'e' || l == 'E') {
            r = "ES VOCAL";
        }
        else if (l == 'i' || l == 'I') {
            r = "ES VOCAL";
        }
        else if (l == 'o' || l == 'O') {
            r = "ES VOCAL";
        }
        else if (l == 'u' || l == 'U') {
            r = "ES VOCAL";
        }
        else {
            r = "NO ES VOCAL";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
