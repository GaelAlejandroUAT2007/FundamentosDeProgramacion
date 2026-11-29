using System;
using System.Globalization;

class Problema027 {
    static void Main(string[] args) {
        int n = 0;
        string l = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        switch(n) {
          case 0:
            l = "CERO";
            break;
          case 1:
            l = "UNO";
            break;
          case 2:
            l = "DOS";
            break;
          case 3:
            l = "TRES";
            break;
          case 4:
            l = "CUATRO";
            break;
          case 5:
            l = "CINCO";
            break;
          case 6:
            l = "SEIS";
            break;
          case 7:
            l = "SIETE";
            break;
          case 8:
            l = "OCHO";
            break;
          case 9:
            l = "NUEVE";
            break;
        }
        Console.WriteLine();
        Console.WriteLine("Letra: " + l);
    }
}
