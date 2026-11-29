SubProceso f <- Factorial(num)
    Definir i, f Como Entero;
    f <- 1;
    i <- 1;
    Mientras i<=num Hacer
        f <- f * (i);
        i <- i + 1;
    FinMientras
FinSubProceso

Algoritmo Problema100
    Definir n, f Como Entero;
    Escribir Sin Saltar "Numero: ";
    Leer n;
    f <- Factorial(n);
    Escribir "";
    Escribir "Factorial: ", f;
FinAlgoritmo
