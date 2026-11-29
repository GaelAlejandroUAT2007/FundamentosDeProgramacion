using System;
using System.Globalization;

class Problema076 {
    static void Main(string[] args) {
        int c = 0;
        int i = 0;
        int j = 0;
        int[] a = new int[4];
        int[] b = new int[4];
        Console.Write("Arreglo A  \n");
        Console.Write("========== \n");
        Console.Write("Numero 1: ");
        a[0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        a[1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 3: ");
        a[2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 4: ");
        a[3] = int.Parse(Console.ReadLine().Trim());
        Console.WriteLine();
        Console.Write("Arreglo B  \n");
        Console.Write("========== \n");
        Console.Write("Numero 1: ");
        b[0] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        b[1] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 3: ");
        b[2] = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 4: ");
        b[3] = int.Parse(Console.ReadLine().Trim());
        for (i = 0;i <=3; i++) {
            for (j = 0; j <=3; j++) {
                if (a[i] == b[j]) {
                    c += 1;
                }
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
