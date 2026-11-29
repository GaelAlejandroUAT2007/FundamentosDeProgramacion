using System;
using System.Globalization;

class Problema091 {
    static void Main(string[] args) {
        string n = "";
        string r = "";
        int c = 0;
        Console.Write("Nombre: ");
        n = Console.ReadLine().Trim();
        Console.Write("Cantidad: ");
        c = int.Parse(Console.ReadLine().Trim());
        r = n.Substring(0, c);
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
    }
}
