using System;
using System.Globalization;

class Problema098 {
    static void Main(string[] args) {
        int n = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        ParImpar(n, ref r);
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }

    static void ParImpar(int num, ref string res) {
        string r = "";
        if (num % 2 == 0) {
            r = "PAR";
        }
        else {
            r = "IMPAR";
        }
        res = r;
    }
}
