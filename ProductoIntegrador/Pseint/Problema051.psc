Algoritmo Problema051
    Definir n, d, c, r Como Entero;
    c <- 0;
    Escribir Sin Saltar "Numerador: ";
    Leer n;
    Escribir Sin Saltar "Denominador: ";
    Leer d;
    Mientras n >= d Hacer
        n <- n - (d);
        c <- c + 1;
    FinMientras
    r <- n;
    Escribir "";
    Escribir "Cociente: ", c;
    Escribir "Residuo: ", r;
FinAlgoritmo
