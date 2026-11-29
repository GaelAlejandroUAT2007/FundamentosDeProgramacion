using System;
using System.Globalization;

class Problema084 {
    static void Main(string[] args) {
        int tmp = 0;
        int i = 0;
        int j = 0;
        int LS = 0;
        int[,] n = new int[3, 2];
        Console.Write("Numero (0,0): ");
        n[0, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (0,1): ");
        n[0, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,0): ");
        n[1, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (1,1): ");
        n[1, 1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (2,0): ");
        n[2, 0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero (2,1): ");
        n[2, 1] = int.Parse(Console.ReadLine().Trim());
        LS = 2;
        for (i = 0;i<=LS - 1; i++) {
            for (j = 0;j<=LS - 1; j++) {
                if (n[j, 0] > n[j + 1, 0]) {
                    tmp = n[j, 0];
                    n[j, 0] = n[j + 1, 0];
                    n[j + 1, 0] = tmp;
                }
                if (n[j, 1] > n[j + 1, 1]) {
                    tmp = n[j, 1];
                    n[j, 1] = n[j + 1, 1];
                    n[j + 1, 1] = tmp;
                }
            }
        }
        Console.WriteLine();
        Console.Write("Ordenado por columnas\n");
        Console.WriteLine("Numero (0,0): " + n[0, 0]);
        Console.WriteLine("Numero (0,1): " + n[0, 1]);
        Console.WriteLine("Numero (1,0): " + n[1, 0]);
        Console.WriteLine("Numero (1,1): " + n[1, 1]);
        Console.WriteLine("Numero (2,0): " + n[2, 0]);
        Console.WriteLine("Numero (2,1): " + n[2, 1]);
    }
}
