using System;
using System.Globalization;

class Problema031 {
    static void Main(string[] args) {
        int p = 0;
        string c = "";
        Console.Write("Promedio: ");
        p = int.Parse(Console.ReadLine().Trim());
        if (p >= 0 && p <= 5) {
            c = "PESIMO";
        }
        else if (p >= 6 && p <= 10) {
            c = "MALO";
        }
        else if (p >= 11 && p <= 14) {
            c = "REGULAR";
        }
        else if (p >= 15 && p <= 17) {
            c = "BUENO";
        }
        else if (p >= 18 && p <= 20) {
            c = "EXCELENTE";
        }
        Console.WriteLine();
        Console.WriteLine("Categoria: " + c);
    }
}
