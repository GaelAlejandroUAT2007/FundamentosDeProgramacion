using System;
using System.Globalization;

class Problema075 {
    static void Main(string[] args) {
        int nb = 0;
        int p = 0;
        int i = 0;
        string r = "";
        int[] n = new int[7];
        Console.Write("Numero 1: ");
        n[0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n[1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 3: ");
        n[2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 4: ");
        n[3] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 5: ");
        n[4] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 6: ");
        n[5] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 7: ");
        n[6] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero a buscar: ");
        nb = int.Parse(Console.ReadLine().Trim());
        r = "NO EXISTE";
        p = -1;
        for (i = 0 ; i <=6; i++) {
            if (n[i] == nb) {
                r = "EXISTE";
                p = i;
                break;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
        Console.WriteLine("Posicion: " + p);
    }
}
