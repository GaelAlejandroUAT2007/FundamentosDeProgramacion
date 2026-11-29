using System;
using System.Globalization;

class Problema021 {
    static void Main(string[] args) {
        int t = 0;
        string c = "";
        Console.Write("Temperatura: ");
        t = int.Parse(Console.ReadLine().Trim());
        if (t < 10) {
            c = "FRIO";
        }
        else {
            if (t >= 10 && t <= 20) {
                c = "NUBLADO";
            }
            else {
                if (t >= 21 && t <= 30) {
                    c = "CALOR";
                }
                else {
                    c = "TROPICAL";
                }
            }
        }
        Console.WriteLine();
        Console.WriteLine("Clima: " + c);
    }
}
