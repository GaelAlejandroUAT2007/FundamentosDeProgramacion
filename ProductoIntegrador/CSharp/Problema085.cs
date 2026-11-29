using System;
using System.Globalization;

class Problema085 {
    static void Main(string[] args) {
        int tmp = 0;
        int i = 0;
        int j = 0;
        int x = 0;
        int LS = 0;
        int[,] n = new int[3, 3];
        int[] o = new int[9];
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
        x = 0;
        for (i = 0; i<=2; i++) {
            for (j = 0; j<=2; j++) {
                o[x] = n[i, j];
                x++;
            }
        }
        LS = o.Length - 1;
        for (i = 0;i<=LS - 1;i++) {
            for (j = 0; j <= LS - 1; j++) {
                if (o[j] > o[j + 1]) {
                    tmp = o[j + 1];
                    o[j + 1] = o[j];
                    o[j] = tmp;
                }
            }
        }
        x = 0;
        for (i = 0; i<=2; i++) {
            for (j = 0; j<=2; j++) {
                n[i, j] = o[x];
                x++;
            }
        }
        Console.WriteLine();
        Console.Write("Ordenado\n");
        Console.WriteLine("Numero (0,0): " + n[0, 0]);
        Console.WriteLine("Numero (0,1): " + n[0, 1]);
        Console.WriteLine("Numero (0,2): " + n[0, 2]);
        Console.WriteLine("Numero (1,0): " + n[1, 0]);
        Console.WriteLine("Numero (1,1): " + n[1, 1]);
        Console.WriteLine("Numero (1,2): " + n[1, 2]);
        Console.WriteLine("Numero (2,0): " + n[2, 0]);
        Console.WriteLine("Numero (2,1): " + n[2, 1]);
        Console.WriteLine("Numero (2,2): " + n[2, 2]);
    }
}
