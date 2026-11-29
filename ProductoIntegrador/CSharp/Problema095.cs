using System;
using System.Globalization;

class Problema095 {
    static void Main(string[] args) {
        string f1 = "";
        string f2 = "";
        string c = "";
        int i = 0;
        Console.Write("Frase: ");
        f1 = Console.ReadLine();
        for (i = 0; i<=f1.Length-1; i++) {
            c = f1.Substring(i, 1);
            if (c == " ") {
                c = "*";
            }
            f2 += c;
        }
        Console.WriteLine();
        Console.WriteLine("Frase encriptada: " + f2);
    }
}
