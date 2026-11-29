using System;
using System.Globalization;

class Problema025 {
    static void Main(string[] args) {
        int h = 0;
        int m = 0;
        int s = 0;
        Console.Write("Hora: ");
        h = int.Parse(Console.ReadLine().Trim());
        Console.Write("Minuto: ");
        m = int.Parse(Console.ReadLine().Trim());
        Console.Write("Segundo: ");
        s = int.Parse(Console.ReadLine().Trim());
        s += 1;
        if (s == 60) {
            s = 0;
            m += 1;
            if (m == 60) {
                m = 0;
                h += 1;
                if (h == 24) {
                    h = 0;
                }
            }
        }
        Console.WriteLine();
        Console.WriteLine("Hora: " + h);
        Console.WriteLine("Minuto: " + m);
        Console.WriteLine("Segundo: " + s);
    }
}
