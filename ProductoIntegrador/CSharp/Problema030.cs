using System;
using System.Globalization;

class Problema030 {
    static void Main(string[] args) {
        int m = 0;
        string e = "";
        Console.Write("Mes: ");
        m = int.Parse(Console.ReadLine().Trim());
        switch(m) {
          case 1:
          case 2:
          case 3:
            e = "VERANO";
            break;
          case 4:
          case 5:
          case 6:
            e = "OTOÑO";
            break;
          case 7:
          case 8:
          case 9:
            e = "INVIERNO";
            break;
          case 10:
          case 11:
          case 12:
            e = "PRIMAVERA";
            break;
        }
        Console.WriteLine();
        Console.WriteLine("Estacion: " + e);
    }
}
