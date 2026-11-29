Algoritmo Problema055
    Definir n, b, d, i, r Como Entero;
    i <- 0;
    r <- 0;
    Escribir Sin Saltar "Numero Base 10: ";
    Leer n;
    Escribir Sin Saltar "Convertir a base: ";
    Leer b;
    Mientras n > 0 Hacer
        d <- n  MOD  b;
        n <- trunc(n / (b));
        i <- i * 10 + d;
    FinMientras
    Mientras i > 0 Hacer
        d <- i  MOD  10;
        i <- trunc(i / (10));
        r <- r * 10 + d;
    FinMientras
    Escribir "";
    Escribir "Resultado: ", r;
FinAlgoritmo
