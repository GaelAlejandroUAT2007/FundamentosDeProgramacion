using System;
using System.Globalization;

class Problema082 {
    static void Main(string[] args) {
        int i = 0;
        int j = 0;
        int[,] a = new int[2, 2];
        int[,] b = new int[2, 2];
        int[,] c = new int[2, 2];
        Console.Write("Arreglos A: \n");
        Console.Write("=========== \n");
        Console.Write("Numero (0,0): ");
        a[0, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (0,1): ");
        a[0, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,0): ");
        a[1, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,1): ");
        a[1, 1] = int.Parse(Console.ReadLine().Trim());
        Console.WriteLine();
        Console.Write("Arreglos B: \n");
        Console.Write("=========== \n");
        Console.Write("Numero (0,0): ");
        b[0, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (0,1): ");
        b[0, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,0): ");
        b[1, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,1): ");
        b[1, 1] = int.Parse(Console.ReadLine().Trim());
        for (i = 0; i<=1; i++) {
            for (j = 0; j<=1; j++) {
                c[i, j] = a[i, j] + b[i, j];
            }
        }
        Console.Write("Arreglos C: \n");
        Console.Write("=========== \n");
        Console.WriteLine("Numero (0,0): " + c[0, 0]);
        Console.WriteLine("Numero (0,1): " + c[0, 1]);
        Console.WriteLine("Numero (1,0): " + c[1, 0]);
        Console.WriteLine("Numero (1,1): " + c[1, 1]);
    }
}
