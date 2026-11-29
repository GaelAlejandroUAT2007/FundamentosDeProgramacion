using System;
using System.Globalization;

class Problema015 {
    static void Main(string[] args) {
        int n = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        if (n % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
