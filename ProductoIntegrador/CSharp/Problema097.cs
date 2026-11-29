using System;
using System.Globalization;

class Problema097 {
    static void Main(string[] args) {
        int n1 = 0;
        int n2 = 0;
        int m = 0;
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        m = Mayor(n1, n2);
        Console.WriteLine();
        Console.WriteLine("Mayor: " + m);
    }

    static int Mayor(int n1, int n2) {
        int m = 0;
        if (n1 > n2) {
            m = n1;
        }
        if (n2 > n1) {
            m = n2;
        }
        return m;
    }
}
