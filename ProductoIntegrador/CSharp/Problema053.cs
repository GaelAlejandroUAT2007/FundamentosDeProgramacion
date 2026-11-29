using System;
using System.Globalization;

class Problema053 {
    static void Main(string[] args) {
        int n = 0;
        int i = 0;
        bool flag = false;
        string r = "";
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        flag = true;
        i = 2;
        while (i <= n / 2) {
            if (n % i == 0) {
                flag = false;
                break;
            }
            i++;
        }
        if (flag) {
            r = "ES PRIMO";
        }
        else {
            r = "NO ES PRIMO";
        }
        Console.WriteLine();
        Console.WriteLine("Respuesta: " + r);
    }
}
