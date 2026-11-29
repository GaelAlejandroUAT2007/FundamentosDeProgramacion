using System;
using System.Globalization;

class Problema092 {
    static void Main(string[] args) {
        string p = "";
        string t = "";
        string u = "";
        string n = "";
        string c = "";
        string l = "";
        Console.Write("Nombre: ");
        n = Console.ReadLine().Trim();
        p = n.Substring(0, 1);
        t = n.Substring(2, 1);
        u = n.Substring(n.Length-1, 1);
        l = n.Length.ToString();
        c = p + t + u + l;
        Console.WriteLine();
        Console.WriteLine("Codigo: " + c);
    }
}
