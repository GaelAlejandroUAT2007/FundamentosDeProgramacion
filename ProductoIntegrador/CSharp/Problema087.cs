using System;
using System.Globalization;

class Problema087 {
    static void Main(string[] args) {
        string nom = "";
        string ape = "";
        string nomape = "";
        Console.Write("Nombre: ");
        nom = Console.ReadLine().Trim();
        Console.Write("Apellido: ");
        ape = Console.ReadLine().Trim();
        nomape = nom + ", " + ape;
        Console.WriteLine();
        Console.WriteLine("Nombre y Apellido: " + nomape);
    }
}
