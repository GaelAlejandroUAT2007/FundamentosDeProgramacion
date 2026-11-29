using System;
using System.Globalization;

class Problema099 {
    static void Main(string[] args) {
        int n = 0;
        int c = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        c = CantidadDigitos(n);
        Console.WriteLine();
        Console.WriteLine("Cant. Digitos: " + c);
    }

    static int CantidadDigitos(int num) {
        int c = 0;
        while (num > 0) {
            num = num / 10;
            c += 1;
        }
        return c;
    }
}
