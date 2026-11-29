using System;
using System.Globalization;

class Problema039 {
    static void Main(string[] args) {
        int d = 0;
        int m = 0;
        int a = 0;
        int dmax = 0;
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
        d = d + 1;
        if (d > dmax) {
            d = 1;
            m +=1;
            if (m == 13) {
                m = 1;
                a++;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Dia: " + d);
        Console.WriteLine("Mes: " + m);
        Console.WriteLine("Año: " + a);
    }
}
