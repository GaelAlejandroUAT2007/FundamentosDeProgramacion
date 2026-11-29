using System;
using System.Globalization;

class Problema010 {
    static void Main(string[] args) {
        const int HORA = 3600;
        const int MINUTO = 60;
        int t = 0;
        int h = 0;
        int m = 0;
        int s = 0;
        Console.Write("Tiempo en segundos: ");
        t = int.Parse(Console.ReadLine().Trim());
        h = t / HORA;
        t = t % HORA;
        m = t / MINUTO;
        s = t % MINUTO;
        Console.WriteLine();
        Console.WriteLine("Hora: " + h);
        Console.WriteLine("Minuto: " + m);
        Console.WriteLine("Segundo: " + s);
    }
}
