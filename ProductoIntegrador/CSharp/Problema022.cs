using System;
using System.Globalization;

class Problema022 {
    static void Main(string[] args) {
        const double DESC_G = 0.15;
        const double DESC_A = 0.2;
        const double REC_G = 0.1;
        const double REC_A = 0.05;
        double mc = 0.0;
        double m = 0.0;
        double tp = 0.0;
        char tc = ' ';
        char fp = ' ';
        string r = "";
        Console.Write("Monto de compra: ");
        mc = double.Parse(Console.ReadLine().Trim(), CultureInfo.InvariantCulture);
        Console.Write("Tipo de cliente: ");
        tc = Console.ReadLine().Trim()[0];
        Console.Write("Forma de pago: ");
        fp = Console.ReadLine().Trim()[0];
        if (tc == 'G') {
            if (fp == 'C') {
                m = mc * DESC_G;
                tp = mc - m;
                r = "DESCUENTO 15%";
            }
            else {
                m = mc * REC_G;
                tp = mc + m;
                r = "RECARGO 10%";
            }
        }
        else {
            if (fp == 'C') {
                m = mc * DESC_A;
                tp = mc - m;
                r = "DESCUENTO 20%";
            }
            else {
                m = mc * REC_A;
                tp = mc + m;
                r = "RECARGO 5%";
            }
        }
        Console.WriteLine();
        Console.WriteLine(r + ": " + m);
        Console.WriteLine("Total a pagar: " + tp);
    }
}
