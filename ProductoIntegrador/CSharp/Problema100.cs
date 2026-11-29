using System;
using System.Globalization;

class Problema100 {
    static void Main(string[] args) {
        int n = 0;
        int f = 0;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        f = Factorial(n);
        Console.WriteLine();
        Console.WriteLine("Factorial: " + f);
    }

    static int Factorial(int num) {
        int i = 0;
        int f = 0;
        f = 1;
        for (i = 1; i<=num; i++) {
            f *= i;
        }
        return f;
    }
}
