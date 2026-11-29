using System;
using System.Globalization;

class Problema026 {
    static void Main(string[] args) {
        int n = 0;
        string e = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        switch(n) {
          case 1:
            e = "VERANO";
            break;
          case 2:
            e = "OTOÑO";
            break;
          case 3:
            e = "INVIERNO";
            break;
          case 4:
            e = "PRIMAVERA";
            break;
        }
        Console.WriteLine();
        Console.WriteLine("Estacion: " + e);
    }
}
