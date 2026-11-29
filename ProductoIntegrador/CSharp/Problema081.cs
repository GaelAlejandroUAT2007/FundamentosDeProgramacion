using System;
using System.Globalization;

class Problema081 {
    static void Main(string[] args) {
        int nb = 0;
        int i = 0;
        int j = 0;
        int p1 = 0;
        int p2 = 0;
        string r = "";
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
        Console.Write("Numero a buscar: ");
        nb = int.Parse(Console.ReadLine().Trim());
        r = "NO EXISTE";
        p1 = -1;
        p2 = -1;
        for (i = 0; i<=3;i++) {
            for (j = 0;j<=2;j++) {
                if (n[i, j] == nb) {
                    r = "SI EXISTE";
                    p1 = i;
                    p2 = j;
                    break;
                }
            }
            if (r == "SI EXISTE") {
                break;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
        Console.WriteLine("Posicion 1era Dim.: " + p1);
        Console.WriteLine("Posicion 2da Dim.: " + p2);
    }
}
