using System;
using System.Globalization;

class Problema069 {
    static void Main(string[] args) {
        int n = 0;
        int c = 0;
        int i = 0;
        int j = 0;
        bool flag = false;
        Console.Write("Numero: ");
        n = int.Parse(Console.ReadLine().Trim());
        for (i = 2; i<=n; i++) {
            flag = true;
            for (j = 2; j <= i / 2; j ++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                c += 1;
                flag = true;
            }
        }
        Console.WriteLine();
        Console.WriteLine("Cantidad: " + c);
    }
}
