using System;
using System.Globalization;

class Problema038 {
    static void Main(string[] args) {
        int d = 0;
        int m = 0;
        int a = 0;
        int dmax = 0;
        string r = "";
        Console.Write("Dia: ");
        d = int.Parse(Console.ReadLine().Trim());
        Console.Write("Mes: ");
        m = int.Parse(Console.ReadLine().Trim());
        Console.Write("Año: ");
        a = int.Parse(Console.ReadLine().Trim());
        switch(m) {
          case 1:
          case 3:
          case 5:
          case 7:
          case 8:
          case 10:
          case 12:
            dmax = 31;
            break;
          case 4:
          case 6:
          case 9:
          case 11:
            dmax = 30;
            break;
          case 2:
            if (a % 4 == 0 && (!(a % 100 == 0) || a % 400 == 0)) {
                dmax = 29;
            }
            else {
                dmax = 28;
            }
          break;
        }
        if ((d > 0 && d <= dmax) && (m > 0 && m < 13) && a > 0) {
            r = "CORRECTO";
        }
        else {
            r = "INCORRECTO";
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
    }
}
