using System;
using System.Globalization;

class Problema093 {
    static void Main(string[] args) {
        string f = "";
        string l = "";
        int c = 0;
        int i = 0;
        Console.Write("Frase: ");
        f = Console.ReadLine();
        Console.Write("Letra: ");
        l = Console.ReadLine().Trim();
        for (i = 0;i<=f.Length-1;i++) {
            if (char.ToUpper(f[i])==char.ToUpper(l[0])) {
                c++;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
