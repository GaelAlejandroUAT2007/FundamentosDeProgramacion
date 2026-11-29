using System;
using System.Globalization;

class Problema012 {
    static void Main(string[] args) {
        int n = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        if (n > 0) {
            r = "POSITIVO";
        }
        if (n < 0) {
            r = "NEGATIVO";
        }
        if (n == 0) {
            r = "NEUTRO";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
