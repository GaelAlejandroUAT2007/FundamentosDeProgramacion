using System;
using System.Globalization;

class Problema054 {
    static void Main(string[] args) {
        int n = 0;
        int b = 0;
        int d = 0;
        bool flag = false;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        Console.Write("Base: ");
        b = int.Parse(Console.ReadLine().Trim());
        flag = true;
        while (n > 0) {
            d = n % 10;
            n /= 10;
            if (d >= b) {
                flag = false;
                break;
            }
        }
        if (flag) {
            r = "BASE CORRECTA";
        }
        else {
            r = "BASE INCORRECTA";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
