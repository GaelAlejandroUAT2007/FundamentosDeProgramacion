using System;
using System.Globalization;

class Problema037 {
    static void Main(string[] args) {
        int d1 = 0;
        int d2 = 0;
        int d3 = 0;
        string p = "";
        Console.Write("Dado 1: ");
        d1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Dado 2: ");
        d2 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Dado 3: ");
        d3 = int.Parse(Console.ReadLine().Trim());
        if (d1 == 6 && d2 == 6 && d3 == 6) {
            p = "ORO";
        }
        else if (d1 == 6 && d2 == 6 || d1 == 6 && d3 == 6 || d2 == 6 && d3 == 6) {
            p = "PLATA";
        }
        else if (d1 == 6 || d2 == 6 || d3 == 6) {
            p = "BRONCE";
        }
        else {
            p = "PERDIO";
        }
        Console.WriteLine();
        Console.WriteLine("Premio: " + p);
    }
}
