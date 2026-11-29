using System;
using System.Globalization;

class Problema096 {
    static void Main(string[] args) {
        int n1 = 0;
        int n2 = 0;
        int s = 0;
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        s = Sumar(n1, n2);
        Console.WriteLine();
        Console.WriteLine("Suma: " + s);
    }

    static int Sumar(int Num1, int Num2) {
        int s = 0;
        s = Num1 + Num2;
        return s;
    }
}
