using System;
using System.Globalization;

class Problema072 {
    static void Main(string[] args) {
        int m = 0;
        int i = 0;
        int[] n = new int[5];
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
        for (i = 0; i <= 4; i++) {
            if (n[i] > m) {
                m = n[i];
            }
        }
        Console.WriteLine();
        Console.WriteLine("Mayor: " + m);
    }
}
