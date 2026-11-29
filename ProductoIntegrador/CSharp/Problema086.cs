using System;
using System.Globalization;

class Problema086 {
    static void Main(string[] args) {
        string nom = "";
        int can = 0;
        Console.Write("Nombre: ");
        nom = Console.ReadLine().Trim();
        can = nom.Length;
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + can);
    }
}
