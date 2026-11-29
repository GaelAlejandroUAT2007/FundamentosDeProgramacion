using System;
using System.Globalization;

class Problema079 {
    static void Main(string[] args) {
        int s0 = 0;
        int s1 = 0;
        int s2 = 0;
        int i = 0;
        int j = 0;
        int[,] n = new int[4, 3];
        Console.Write("Numero (0,0): ");
        n[0, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (0,1): ");
        n[0, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (0,2): ");
        n[0, 2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,0): ");
        n[1, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,1): ");
        n[1, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,2): ");
        n[1, 2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (2,0): ");
        n[2, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (2,1): ");
        n[2, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (2,2): ");
        n[2, 2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (3,0): ");
        n[3, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (3,1): ");
        n[3, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (3,2): ");
        n[3, 2] = int.Parse(Console.ReadLine().Trim());
        for (i = 0; i<=3; i++) {
            s0 += n[i, 0];
            s1 += n[i, 1];
            s2 += n[i, 2];
        }
        Console.WriteLine();
        Console.WriteLine("Suma Col. 0: " + s0);
        Console.WriteLine("Suma Col. 1: " + s1);
        Console.WriteLine("Suma Col. 2: " + s2);
    }
}
