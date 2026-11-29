Algoritmo Problema040
    Definir n, u, d, c, m Como Entero;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Numero: ";
    Leer n;
    Si n <= 3999 Entonces
        u <- n  MOD  10;
        n <- n / 10;
        d <- n  MOD  10;
        n <- n / 10;
        c <- n  MOD  10;
        n <- n / 10;
        m <- n  MOD  10;
        Segun m Hacer
            1:
                r <- "M";
            2:
                r <- "MM";
            3:
                r <- "MMM";
        FinSegun
        Segun c Hacer
            1:
                r <- r + "C";
            2:
                r <- r + "CC";
            3:
                r <- r + "CCC";
            4:
                r <- r + "CD";
            5:
                r <- r + "D";
            6:
                r <- r + "DC";
            7:
                r <- r + "DCC";
            8:
                r <- r + "DCCC";
            9:
                r <- r + "CM";
        FinSegun
        Segun d Hacer
            1:
                r <- r + "X";
            2:
                r <- r + "XX";
            3:
                r <- r + "XXX";
            4:
                r <- r + "XL";
            5:
                r <- r + "L";
            6:
                r <- r + "LX";
            7:
                r <- r + "LXX";
            8:
                r <- r + "LXXX";
            9:
                r <- r + "XC";
        FinSegun
        Segun u Hacer
            1:
                r <- r + "I";
            2:
                r <- r + "II";
            3:
                r <- r + "III";
            4:
                r <- r + "IV";
            5:
                r <- r + "V";
            6:
                r <- r + "VI";
            7:
                r <- r + "VII";
            8:
                r <- r + "VIII";
            9:
                r <- r + "IX";
        FinSegun
    FinSi
    Escribir "";
    Escribir "Romano: ", r;
FinAlgoritmo
