using System;
using System.Globalization;

class Problema080 {
    static void Main(string[] args) {
        int cp = 0;
        int ci = 0;
        int i = 0;
        int j = 0;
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
        for (i = 0;i<=2;i++) {
            for (j = 0;j<=1; j++) {
                if (n[i, j] % 2 == 0) {
                    cp += 1;
                }
                else {
                    ci += 1;
                }
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cant. Pares: " + cp);
        Console.WriteLine("Cant. Impares: " + ci);
    }
}
