using System;
using System.Globalization;

class Problema074 {
    static void Main(string[] args) {
        int c = 0;
        int i = 0;
        int j = 0;
        bool flag = false;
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
        for (i = 0; i<= 4; i++) {
            flag = true;
            for (j = 2; j<=n[i]/2; j++) {
                if (n[i] % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
