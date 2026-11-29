Algoritmo Problema064
    Definir n, i, s Como Real;
    s <- 0;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    i <- 1;
    Mientras i <= n - 1 Hacer
        s <- s + (i / (i + 1));
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Suma: ", s;
FinAlgoritmo
