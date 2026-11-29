using System;
using System.Globalization;

class Problema088 {
    static void Main(string[] args) {
        char c = ' ';
        int a = 0;
        Console.Write("Caracter: ");
        c = Console.ReadLine().Trim()[0];
        a = (int)c;
        Console.WriteLine();
        Console.WriteLine("ASCII: " + a);
    }
}
