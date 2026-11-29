Algoritmo Problema022
    Definir DESC_G Como Real;
    DESC_G <- 0.15;
    Definir DESC_A Como Real;
    DESC_A <- 0.2;
    Definir REC_G Como Real;
    REC_G <- 0.1;
    Definir REC_A Como Real;
    REC_A <- 0.05;
    Definir mc, m, tp Como Real;
    Definir tc, fp Como Caracter;
    Definir r Como Cadena;
    Escribir Sin Saltar "Monto de compra: ";
    Leer mc;
    Escribir Sin Saltar "Tipo de cliente: ";
    Leer tc;
    Escribir Sin Saltar "Forma de pago: ";
    Leer fp;
    Si tc = 'G' Entonces
        Si fp = 'C' Entonces
            m <- mc * DESC_G;
            tp <- mc - m;
            r <- "DESCUENTO 15 MOD ";
        SiNo
            m <- mc * REC_G;
            tp <- mc + m;
            r <- "RECARGO 10 MOD ";
        FinSi
    SiNo
        Si fp = 'C' Entonces
            m <- mc * DESC_A;
            tp <- mc - m;
            r <- "DESCUENTO 20 MOD ";
        SiNo
            m <- mc * REC_A;
            tp <- mc + m;
            r <- "RECARGO 5 MOD ";
        FinSi
    FinSi
    Escribir "";
    Escribir r, ": ", m;
    Escribir "Total a pagar: ", tp;
FinAlgoritmo
