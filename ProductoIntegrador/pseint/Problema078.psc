Algoritmo Problema078
    Definir s, i, j Como Entero;
    s <- 0;
    Definir n Como Entero;
    Dimension n[3,2];
    Escribir Sin Saltar "Numero (0,0): ";
    Leer n[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer n[0,1];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer n[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer n[1,1];
    Escribir Sin Saltar "Numero (2,0): ";
    Leer n[2,0];
    Escribir Sin Saltar "Numero (2,1): ";
    Leer n[2,1];
    i <- 0;
    Mientras i <= 2 Hacer
        j <- 0;
        Mientras j <= 1 Hacer
            s <- s + (n[i,j]);
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    Escribir "";
    Escribir "Suma: ", s;
FinAlgoritmo
