Algoritmo Problema038
    Definir d, m, a, dmax Como Entero;
    dmax <- 0;
    Definir r Como Cadena;
    r <- "";
    Escribir Sin Saltar "Dia: ";
    Leer d;
    Escribir Sin Saltar "Mes: ";
    Leer m;
    Escribir Sin Saltar "Año: ";
    Leer a;
    Segun m Hacer
        1, 3, 5, 7, 8, 10, 12:
            dmax <- 31;
        4, 6, 9, 11:
            dmax <- 30;
        2:
            Si a  MOD  4 = 0  Y  ( NO (a  MOD  100 = 0)  O  a  MOD  400 = 0) Entonces
                dmax <- 29;
            SiNo
                dmax <- 28;
            FinSi
    FinSegun
    Si (d > 0  Y  d <= dmax)  Y  (m > 0  Y  m < 13)  Y  a > 0 Entonces
        r <- "CORRECTO";
    SiNo
        r <- "INCORRECTO";
    FinSi
    Escribir "";
    Escribir "Respuesta: ", r;
FinAlgoritmo
