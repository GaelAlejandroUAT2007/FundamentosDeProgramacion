using System;
using System.Globalization;

class Problema014 {
    static void Main(string[] args) {
        int n = 0;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        if (n % 3 == 0 && n % 5 == 0) {
            r = "SI ES MULTIPLO DE 3 Y 5";
        }
        else {
            r = "NO ES MULTIPLO DE 3 Y 5";
        }
        Console.WriteLine();
        Console.WriteLine("Resultado: " + r);
    }
}
