using System;
using System.Globalization;

class Problema033 {
    static void Main(string[] args) {
        int p = 0;
        string f = "";
        Console.Write("Puntaje: ");
        p = int.Parse(Console.ReadLine().Trim());
        if (p >= 70 && p <= 79) {
            f = "CIENCIAS";
        }
        else if (p >= 80 && p <= 89) {
            f = "INDUSTRIAL";
        }
        else if (p >= 90 && p <= 99) {
            f = "ELECTRONICA";
        }
        else if (p >= 100) {
            f = "SISTEMAS";
        }
        else {
            f = "NINGUNA";
        }
        Console.WriteLine();
        Console.WriteLine("Facultad: " + f);
    }
}
