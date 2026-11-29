using System;
using System.Globalization;

class Problema016 {
    static void Main(string[] args) {
        int n1 = 0;
        int n2 = 0;
        int n3 = 0;
        int m = 0;
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 3: ");
        n3 = int.Parse(Console.ReadLine().Trim());
        if (n1 > n2) {
            if (n1 > n3) {
                m = n1;
            }
            else {
                m = n3;
            }
        }
        else {
            if (n2 > n3) {
                m = n2;
            }
            else {
                m = n3;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Mayor: " + m);
    }
}
