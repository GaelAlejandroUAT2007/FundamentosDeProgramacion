SubProceso s <- Sumar(num Por Referencia)
    Definir s, i Como Entero;
    s <- 0;
    i <- 0;
    Mientras i <= 4 Hacer
        s <- s + (num[i]);
        i <- i + 1;
    FinMientras
FinSubProceso

Algoritmo Problema101
    Definir s Como Entero;
    s <- 0;
    Definir n Como Entero;
    Dimension n[5];
    Escribir Sin Saltar "Numero 1: ";
    Leer n[0];
    Escribir Sin Saltar "Numero 2: ";
    Leer n[1];
    Escribir Sin Saltar "Numero 3: ";
    Leer n[2];
    Escribir Sin Saltar "Numero 4: ";
    Leer n[3];
    Escribir Sin Saltar "Numero 5: ";
    Leer n[4];
    s <- Sumar(n);
    Escribir "";
    Escribir "Suma: ", s;
FinAlgoritmo
