using System;
using System.Globalization;

class Problema102 {
    static void Main(string[] args) {
        int[] n = new int[4];
        Console.Write("Numero 1: ");
        n[0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n[1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 3: ");
        n[2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 4: ");
        n[3] = int.Parse(Console.ReadLine().Trim());
        Ordenar(n);
        Console.WriteLine();
        Console.Write("Ordenado \n");
        Console.WriteLine("Numero 1: " + n[0]);
        Console.WriteLine("Numero 2: " + n[1]);
        Console.WriteLine("Numero 3: " + n[2]);
        Console.WriteLine("Numero 4: " + n[3]);
    }

    static void Ordenar(int[] n) {
        int tmp = 0;
        int i = 0;
        int j = 0;
        int LI = 0;
        int LS = 0;
        LI = 0;
        LS = 3;
        for (i = LI; i <= LS - 1; i++) {
            for (j = LI; j <= LS - 1; j++) {
                if (n[j] > n[j + 1]) {
                    tmp = n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = tmp;
                }
            }
        }
    }
}
