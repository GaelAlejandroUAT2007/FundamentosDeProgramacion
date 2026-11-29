Algoritmo Problema090
    Definir c Como Caracter;
    Definir r Como Cadena;
    Definir a Como Entero;
    Escribir Sin Saltar "Caracter: ";
    Leer c;
    a <- (int)Mayusculas(c);
    Si a >= 48  Y  a <= 57 Entonces
        r <- "ES NUMERO";
    SiNo
        Si a >= 65  Y  a <= 90 Entonces
            r <- "ES LETRA";
        SiNo
            r <- "ES SIMBOLO";
        FinSi
    FinSi
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
