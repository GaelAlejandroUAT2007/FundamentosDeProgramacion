Algoritmo Problema060
    Definir i, n, sp, si Como Entero;
    sp <- 0;
    si <- 0;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    i <- 1;
    Mientras i <= n Hacer
        si <- si + (i);
        i <- i + (2);
    FinMientras
    i <- 2;
    Mientras i <= n Hacer
        sp <- sp + (i);
        i <- i + (2);
    FinMientras
    Escribir "";
    Escribir "Suma pares: ", sp;
    Escribir "Suma impares: ", si;
FinAlgoritmo
