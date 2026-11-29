using System;
using System.Globalization;

class Problema036 {
    static void Main(string[] args) {
        int c = 0;
        int p = 0;
        int precio = 0;
        Console.Write("Calidad: ");
        c = int.Parse(Console.ReadLine().Trim());
        Console.Write("Producto: ");
        p = int.Parse(Console.ReadLine().Trim());
        switch(c) {
          case 1:
            switch(p) {
              case 1:
                precio = 5000;
                break;
              case 2:
                precio = 4500;
                break;
              case 3:
                precio = 4000;
                break;
            }
            break;
          case 2:
            switch(p) {
              case 1:
                precio = 4500;
                break;
              case 2:
                precio = 4000;
                break;
              case 3:
                precio = 3500;
                break;
            }
            break;
          case 3:
            switch(p) {
              case 1:
                precio = 4000;
                break;
              case 2:
                precio = 3500;
                break;
              case 3:
                precio = 3000;
                break;
            }
          break;
        }
        Console.WriteLine();
        Console.WriteLine("Precio: " + precio);
    }
}
