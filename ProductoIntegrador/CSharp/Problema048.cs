using System;
using System.Globalization;

class Problema048 {
    static void Main(string[] args) {
        int i = 0;
        int n1 = 0;
        int n2 = 0;
        int s1 = 0;
        int s2 = 0;
        string r = "";
        Console.Write("Numero 1: ");
        n1 = int.Parse(Console.ReadLine().Trim());
        Console.Write("Numero 2: ");
        n2 = int.Parse(Console.ReadLine().Trim());
        i = 1;
        while (i <= n1 / 2) {
            if (n1 % i == 0) {
                s1 += i;
            }
            i++;
        }
        i = 1;
        while (i <= n2 / 2) {
            if (n2 % i == 0) {
                s2 += i;
            }
            i++;
        }
        if (n1 == s2 && n2 == s1) {
            r = "SON AMIGOS";
        }
        else {
            r = "NO SON AMIGOS";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
