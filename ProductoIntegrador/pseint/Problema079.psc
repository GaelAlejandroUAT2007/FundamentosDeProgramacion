Algoritmo Problema079
    Definir s0, s1, s2, i, j Como Entero;
    s0 <- 0;
    s1 <- 0;
    s2 <- 0;
    Definir n Como Entero;
    Dimension n[4,3];
    Escribir Sin Saltar "Numero (0,0): ";
    Leer n[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer n[0,1];
    Escribir Sin Saltar "Numero (0,2): ";
    Leer n[0,2];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer n[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer n[1,1];
    Escribir Sin Saltar "Numero (1,2): ";
    Leer n[1,2];
    Escribir Sin Saltar "Numero (2,0): ";
    Leer n[2,0];
    Escribir Sin Saltar "Numero (2,1): ";
    Leer n[2,1];
    Escribir Sin Saltar "Numero (2,2): ";
    Leer n[2,2];
    Escribir Sin Saltar "Numero (3,0): ";
    Leer n[3,0];
    Escribir Sin Saltar "Numero (3,1): ";
    Leer n[3,1];
    Escribir Sin Saltar "Numero (3,2): ";
    Leer n[3,2];
    i <- 0;
    Mientras i<=3 Hacer
        s0 <- s0 + (n[i,0]);
        s1 <- s1 + (n[i,1]);
        s2 <- s2 + (n[i,2]);
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Suma Col. 0: ", s0;
    Escribir "Suma Col. 1: ", s1;
    Escribir "Suma Col. 2: ", s2;
FinAlgoritmo
