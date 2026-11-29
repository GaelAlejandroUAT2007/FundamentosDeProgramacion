using System;
using System.Globalization;

class Problema035 {
    static void Main(string[] args) {
        int m = 0;
        int a = 0;
        int d = 0;
        string ml = "";
        Console.Write("Mes: ");
        m = int.Parse(Console.ReadLine().Trim());
        Console.Write("Año: ");
        a = int.Parse(Console.ReadLine().Trim());
        switch(m) {
          case 1:
            d = 31;
            ml = "ENERO";
            break;
          case 2:
            if (a % 4 == 0 && (a % 100 != 0 || a % 400 == 0)) {
                d = 29;
            }
            else {
                d = 28;
            }
            ml = "FEBRERO";
            break;
          case 3:
            d = 31;
            ml = "MARZO";
            break;
          case 4:
            d = 30;
            ml = "ABRIL";
            break;
          case 5:
            d = 31;
            ml = "MAYO";
            break;
          case 6:
            d = 30;
            ml = "JUNIO";
            break;
          case 7:
            d = 31;
            ml = "JULIO";
            break;
          case 8:
            d = 31;
            ml = "AGOSTO";
            break;
          case 9:
            d = 30;
            ml = "SEPTIEMBRE";
            break;
          case 10:
            d = 31;
            ml = "OCTUBRE";
            break;
          case 11:
            d = 30;
            ml = "NOVIEMBRE";
            break;
          case 12:
            d = 31;
            ml = "DICIEMBRE";
            break;
        }
        Console.WriteLine();
        Console.WriteLine("Mes: " + ml);
        Console.WriteLine("Dias: " + d);
    }
}
