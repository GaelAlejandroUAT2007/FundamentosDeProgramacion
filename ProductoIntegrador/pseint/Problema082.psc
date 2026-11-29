Algoritmo Problema082
    Definir i, j Como Entero;
    Definir a Como Entero;
    Dimension a[2,2];
    Definir b Como Entero;
    Dimension b[2,2];
    Definir c Como Entero;
    Dimension c[2,2];
    Escribir Sin Saltar "Arreglos A: \n";
    Escribir Sin Saltar "====== \n";
    Escribir Sin Saltar "Numero (0,0): ";
    Leer a[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer a[0,1];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer a[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer a[1,1];
    Escribir "";
    Escribir Sin Saltar "Arreglos B: \n";
    Escribir Sin Saltar "====== \n";
    Escribir Sin Saltar "Numero (0,0): ";
    Leer b[0,0];
    Escribir Sin Saltar "Numero (0,1): ";
    Leer b[0,1];
    Escribir Sin Saltar "Numero (1,0): ";
    Leer b[1,0];
    Escribir Sin Saltar "Numero (1,1): ";
    Leer b[1,1];
    i <- 0;
    Mientras i<=1 Hacer
        j <- 0;
        Mientras j<=1 Hacer
            c[i,j] <- a[i,j] + b[i,j];
            j <- j + 1;
        FinMientras
        i <- i + 1;
    FinMientras
    Escribir Sin Saltar "Arreglos C: \n";
    Escribir Sin Saltar "====== \n";
    Escribir "Numero (0,0): ", c[0][0];
    Escribir "Numero (0,1): ", c[0][1];
    Escribir "Numero (1,0): ", c[1][0];
    Escribir "Numero (1,1): ", c[1][1];
FinAlgoritmo
